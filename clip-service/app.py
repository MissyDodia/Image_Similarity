from fastapi import FastAPI, UploadFile, File
import clip
import torch
from PIL import Image
import io

app = FastAPI()

device = "cuda" if torch.cuda.is_available() else "cpu"
model, preprocess = clip.load("ViT-B/32", device=device)


@app.get("/")
def root():
    return {"status": "CLIP service is running"}

@app.post("/embed")
async def embed_image(file: UploadFile = File(...)):
    image_bytes = await file.read()
    image = Image.open(io.BytesIO(image_bytes)).convert("RGB")

    image_input = preprocess(image).unsqueeze(0).to(device)

    with torch.no_grad():
        embedding = model.encode_image(image_input)

    vector = embedding[0].cpu().numpy().tolist()

    return {
        "dimension": len(vector),
        "vector": vector
    }
