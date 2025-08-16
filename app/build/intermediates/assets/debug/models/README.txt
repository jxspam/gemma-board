GEMMA MODEL REQUIRED
====================

To enable AI-powered categorization, you need to add the Gemma model file here.

INSTRUCTIONS:
1. Download the quantized Gemma 1B model (TensorFlow Lite format)
2. Name the file: gemma_1b_quantized.tflite
3. Place it in this directory: app/src/main/assets/models/

The model file should be approximately 1-2GB in size.

You can obtain the model from:
- Google's Gemma repository
- TensorFlow Hub
- Kaggle Models

Note: The app will work without the model but will use basic pattern matching
instead of AI categorization.
