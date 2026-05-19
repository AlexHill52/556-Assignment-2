package com.ispm.app;

import androidx.annotation.NonNull;
import androidx.biometric.BiometricPrompt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;

public class SendWithBusterFragment extends Fragment implements View.OnClickListener {

    private Context context;

    private Button twenty, fourty, sixty, eighty, one, two, five, thousand;
    private Button[] buttons = {twenty, fourty, sixty, eighty, one, two, five, thousand};

    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";
    private String mParam1;
    private String mParam2;

    private String[] items = {"Freedom Found", "Bronco Built", "High-Yield"};
    AutoCompleteTextView autoCompleteTextView;
    ArrayAdapter<String> arrayAdapter;

    BiometricPrompt biometricPrompt;
    BiometricPrompt.PromptInfo promptInfo;
    ConstraintLayout mMainLayout;

    public SendWithBusterFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment MessagesFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static SendWithBusterFragment newInstance(String param1, String param2) {
        SendWithBusterFragment fragment = new SendWithBusterFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
        ((SendWithBusterActivity) getActivity()).getSupportActionBar().setTitle("Send With Buster");

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        View rootview = inflater.inflate(R.layout.fragment_send_with_buster, container, false);

        autoCompleteTextView = rootview.findViewById(R.id.from_account);
        arrayAdapter = new ArrayAdapter<String>(context, R.layout.list_view, items);

        autoCompleteTextView.setAdapter(arrayAdapter);
        autoCompleteTextView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                String item = adapterView.getItemAtPosition(i).toString();
            }
        });

        Button button = (Button) rootview.findViewById(R.id.send);

        button.setOnClickListener(view -> {
            replaceActivity(new AuthenticateActivity());
        });

        twenty = (Button) rootview.findViewById(R.id.twenty);
        twenty.setOnClickListener(this);
        fourty = (Button) rootview.findViewById(R.id.fourty);
        fourty.setOnClickListener(this);
        sixty = (Button) rootview.findViewById(R.id.sixty);
        sixty.setOnClickListener(this);
        eighty = (Button) rootview.findViewById(R.id.eighty);
        eighty.setOnClickListener(this);
        one = (Button) rootview.findViewById(R.id.one_hundred);
        one.setOnClickListener(this);
        two = (Button) rootview.findViewById(R.id.two_hundred);
        two.setOnClickListener(this);
        five = (Button) rootview.findViewById(R.id.five_hundred);
        five.setOnClickListener(this);
        thousand = (Button) rootview.findViewById(R.id.one_thousand);
        thousand.setOnClickListener(this);

        // Inflate the layout for this fragment
        return rootview;
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.twenty:
                Log.d("ya,", " you selected 20.");
                break;
            case R.id.fourty:
                Log.d("ya,", " you selected 40.");
                break;
            case R.id.sixty:
                Log.d("ya,", " you selected 60.");
                break;
            case R.id.eighty:
                Log.d("ya,", " you selected 80.");
                break;
            case R.id.one_hundred:
                Log.d("ya,", " you selected 100.");
                break;
            case R.id.two_hundred:
                Log.d("ya,", " you selected 200.");
                break;
            case R.id.five_hundred:
                Log.d("ya,", " you selected 500.");
                break;
            case R.id.one_thousand:
                Log.d("ya,", " you selected 1000.");
                break;
            default:
                break;
        }
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.context = context;
    }

    private void replaceActivity(Activity activity) {
        Intent intent = new Intent(getActivity(), activity.getClass());

        intent.setFlags(
                Intent.FLAG_ACTIVITY_NO_ANIMATION
                        | Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_MULTIPLE_TASK
        );

        startActivity(intent);
    }

}
