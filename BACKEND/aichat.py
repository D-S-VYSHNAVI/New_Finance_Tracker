from flask import Flask, request, jsonify
from flask_cors import CORS
import google.generativeai as genai

# ✅ Set your API key here
GOOGLE_API_KEY =" AIzaSyApZv60UYMghKyYf0SQax5I-oHGzEUbEDM"  # Replace with your key

# ✅ Configure Gemini AI
genai.configure(api_key=GOOGLE_API_KEY)
model = genai.GenerativeModel(model_name="gemini-1.5-flash")

# ✅ Flask setup
app = Flask(__name__)
CORS(app)  # Allow requests from Angular frontend

# ✅ Conversation memory (optional)
conversation = []

@app.route('/chat', methods=['POST'])
def chat():
    data = request.get_json()
    user_message = data.get('message', '')

    # Add user message to conversation
    conversation.append({"role": "user", "parts": [{"text": user_message}]})

    try:
        # Generate response from Gemini
        response = model.generate_content(conversation)
        bot_reply = response.text

        # Add model reply to conversation
        conversation.append({"role": "model", "parts": [{"text": bot_reply}]})

        return jsonify({"response": bot_reply})
    except Exception as e:
        return jsonify({"response": f"Error: {str(e)}"}), 500

@app.route('/clear', methods=['POST'])
def clear_chat():
    conversation.clear()
    return jsonify({"message": "Chat history cleared"})

if __name__ == '__main__':
    app.run(debug=True)
