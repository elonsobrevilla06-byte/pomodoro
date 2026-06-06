package com.example.pomodoro;

import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AiChatBot extends AppCompatActivity {
        EditText message;
        Button sendMessage;
        LinearLayout ChatLayout;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_ai_chat_bot);

        message = findViewById(R.id.txtMessageAi);
        sendMessage = findViewById(R.id.btnMessage);
        ChatLayout = findViewById(R.id.ChatLayout);


        sendMessage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String chat = message.getText().toString();
                if(!chat.isEmpty()){
                    userMessage("You: " + chat);
                    String reply = botReply(chat);
                    botMessage("Bot: " + reply);
                }

            }
        });

    }
    public void botMessage(String message){
       EditText text = new EditText(this);
        text.setTextSize(20);
        text.setBackgroundResource(R.drawable.custom_chat);
        text.setTypeface(null, Typeface.ITALIC);
        text.setText(message);
        text.setPadding(8,10,10,10);

        
        ChatLayout.addView(text);

    }
    public void userMessage(String Message){
        EditText text = new EditText(this);
        text.setBackgroundResource(R.drawable.custom_chat);
        text.setText(Message);
        text.setTextSize(20);
        text.setTextColor(Color.GREEN);
        text.setPadding(8,10,10,8);
        ChatLayout.addView(text);
    }
    public String botReply(String botreply){
     String  reply = botreply.toLowerCase();
     if(reply.contains("what is this app")) return "This is a Pomodoro app to help you study";
     if(reply.contains("is this good")) return "Absolutely";
     if(reply.contains("love you"))  return "I Love You Too";
     if(reply.contains("love")) return "How can I help you love";
     if(reply.contains("hi")) return "Hello";
     if(reply.contains("help")) return "How can i help you?";
     if(reply.contains("why")) return "I don't know";
     if(reply.contains("1+1")) return "2";
     if(reply.contains("2+2")) return "4";

     return "I Dont know that yet";

    }
}