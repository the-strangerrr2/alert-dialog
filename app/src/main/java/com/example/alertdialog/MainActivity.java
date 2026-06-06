package com.example.alertdialog;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.inputmethod.InputMethodManager;
import android.content.Context;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private TextView resultText;
    private int selectedColor = -1;

    private final String[] colors = {"قرمز", "آبی", "سبز", "زرد"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        resultText = findViewById(R.id.resultText);

        Button simpleButton = findViewById(R.id.simpleDialogButton);
        Button confirmButton = findViewById(R.id.confirmDialogButton);
        Button listButton = findViewById(R.id.listDialogButton);
        Button inputButton = findViewById(R.id.inputDialogButton);
        Button resetButton = findViewById(R.id.resetButton);

        simpleButton.setOnClickListener(v -> showSimpleDialog());
        confirmButton.setOnClickListener(v -> showConfirmDialog());
        listButton.setOnClickListener(v -> showListDialog());
        inputButton.setOnClickListener(v -> showInputDialog());
        resetButton.setOnClickListener(v -> resetResult());
    }

    private void showSimpleDialog() {
        new AlertDialog.Builder(this)
                .setTitle("پیام برنامه")
                .setMessage("این یک نمونه ساده از AlertDialog در اندروید است.")
                .setIcon(android.R.drawable.ic_dialog_info)
                .setPositiveButton("باشه", (dialog, which) -> {
                    resultText.setText("دیالوگ پیام ساده نمایش داده شد.");
                    Toast.makeText(this, "پیام بسته شد", Toast.LENGTH_SHORT).show();
                })
                .show();
    }

    private void showConfirmDialog() {
        new AlertDialog.Builder(this)
                .setTitle("خروج از برنامه")
                .setMessage("آیا مطمئن هستید که می‌خواهید برنامه بسته شود؟")
                .setIcon(android.R.drawable.ic_dialog_alert)
                .setPositiveButton("بله", (dialog, which) -> {
                    resultText.setText("کاربر گزینه بله را انتخاب کرد.");
                    finish();
                })
                .setNegativeButton("خیر", (dialog, which) ->
                        resultText.setText("خروج از برنامه لغو شد."))
                .setNeutralButton("بعدا", (dialog, which) ->
                        resultText.setText("تصمیم به بعد موکول شد."))
                .show();
    }

    private void showListDialog() {
        new AlertDialog.Builder(this)
                .setTitle("انتخاب رنگ")
                .setSingleChoiceItems(colors, selectedColor, (dialog, which) -> selectedColor = which)
                .setPositiveButton("انتخاب", (dialog, which) -> {
                    if (selectedColor == -1) {
                        resultText.setText("هیچ رنگی انتخاب نشده است.");
                    } else {
                        resultText.setText("رنگ انتخاب شده: " + colors[selectedColor]);
                    }
                })
                .setNegativeButton("انصراف", (dialog, which) ->
                        resultText.setText("انتخاب رنگ لغو شد."))
                .show();
    }

    private void showInputDialog() {
        final EditText input = new EditText(this);
        input.setHint("نام خود را وارد کنید");
        input.setSingleLine(true);
        input.setTextDirection(EditText.TEXT_DIRECTION_RTL);
        input.setGravity(Gravity.RIGHT);
        input.setPadding(dp(12), dp(8), dp(12), dp(8));

        LinearLayout box = new LinearLayout(this);
        box.setPadding(dp(20), dp(4), dp(20), 0);
        box.addView(input, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT));

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("دریافت نام")
                .setView(box)
                .setPositiveButton("ثبت", null)
                .setNegativeButton("انصراف", (d, which) ->
                        resultText.setText("وارد کردن نام لغو شد."))
                .create();

        dialog.setOnShowListener(d -> {
            input.requestFocus();
            dialog.getWindow().setSoftInputMode(android.view.WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_VISIBLE);

            Button okButton = dialog.getButton(AlertDialog.BUTTON_POSITIVE);
            okButton.setOnClickListener(v -> {
                String name = input.getText().toString().trim();
                if (name.isEmpty()) {
                    input.setError("نام نمی‌تواند خالی باشد");
                    return;
                }

                hideKeyboard(input);
                resultText.setText("سلام " + name + "، نام شما ثبت شد.");
                dialog.dismiss();
            });
        });

        dialog.show();
    }

    private void resetResult() {
        selectedColor = -1;
        resultText.setText("هنوز گزینه‌ای انتخاب نشده است.");
    }

    private void hideKeyboard(EditText input) {
        InputMethodManager manager = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
        if (manager != null) {
            manager.hideSoftInputFromWindow(input.getWindowToken(), 0);
        }
    }

    private int dp(int value) {
        return (int) (value * getResources().getDisplayMetrics().density + 0.5f);
    }
}
