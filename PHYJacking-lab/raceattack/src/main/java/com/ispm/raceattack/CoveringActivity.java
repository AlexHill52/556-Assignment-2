package com.ispm.raceattack;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class CoveringActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.covering);

        getWindow().addFlags(
                WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL |
                        WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE |
                        WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS
        );

        View screen = findViewById(R.id.screenFrame);
        screen.setBackgroundColor(Color.DKGRAY);
        screen.setAlpha(0.5f);
    }

    @Override
    protected void onPause() {

        /*
         *  Action 2.1.3
         *
         *      Create a class and a global variable to keep track of the
         *      number of screen transitions and increment it here
         */

        super.onPause();
    }

}
