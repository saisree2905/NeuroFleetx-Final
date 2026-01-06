import { useState } from "react";
import { MessageCircle, X } from "lucide-react";
import axios from "axios";

const Chatbot = () => {
  const [open, setOpen] = useState(false);
  const [messages, setMessages] = useState([]);
  const [input, setInput] = useState("");

  const openChat = () => {
    setOpen(true);
    setMessages([
      {
        sender: "bot",
        text: "👋 Hi! I’m the NeuroFleetX Passenger Assistant. How can I help you today?"
      }
    ]);
  };

  const closeChat = () => {
    setOpen(false);
    setMessages([]);
    setInput("");
  };

  const sendMessage = async () => {
    if (!input.trim()) return;

    const userMsg = { sender: "user", text: input };
    setMessages((prev) => [...prev, userMsg]);

    try {
      const res = await axios.post(
        `${import.meta.env.VITE_API_URL}/api/chatbot/message`,
        { message: input }
      );

      setMessages((prev) => [
        ...prev,
        { sender: "bot", text: res.data.reply }
      ]);
    } catch {
      setMessages((prev) => [
        ...prev,
        {
          sender: "bot",
          text: "⚠️ Unable to reach support service right now. Please try again."
        }
      ]);
    }

    setInput("");
  };

  return (
    <>
      {/* Floating Chat Button */}
      {!open && (
        <button
          onClick={openChat}
          className="fixed bottom-6 right-6 bg-blue-600 text-white p-4 rounded-full shadow-lg hover:scale-105 transition"
        >
          <MessageCircle />
        </button>
      )}

      {/* Chat Window */}
      {open && (
        <div className="fixed bottom-6 right-6 w-96 bg-white rounded-xl shadow-2xl border flex flex-col">
          
          {/* Header */}
          <div className="flex justify-between items-center bg-blue-600 text-white px-4 py-3 rounded-t-xl">
            <span className="font-semibold">
              Passenger Chatbot 🚌
            </span>
            <button onClick={closeChat}>
              <X />
            </button>
          </div>

          {/* Messages */}
          <div className="h-80 p-3 overflow-y-auto text-sm space-y-2">
            {messages.map((msg, i) => (
              <div
                key={i}
                className={`p-2 rounded-lg max-w-[85%] ${
                  msg.sender === "user"
                    ? "bg-blue-100 ml-auto text-right"
                    : "bg-gray-100"
                }`}
              >
                {msg.text}
              </div>
            ))}
          </div>

          {/* Input */}
          <div className="flex border-t p-2">
            <input
              className="flex-1 border rounded px-2 py-1 text-sm"
              placeholder="Ask about ETA, booking, tracking..."
              value={input}
              onChange={(e) => setInput(e.target.value)}
              onKeyDown={(e) => e.key === "Enter" && sendMessage()}
            />
            <button
              onClick={sendMessage}
              className="ml-2 bg-blue-600 text-white px-4 rounded"
            >
              Send
            </button>
          </div>
        </div>
      )}
    </>
  );
};

export default Chatbot;
