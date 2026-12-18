package com.yangdai.calc.main.sheets;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.fragment.app.Fragment;

import com.yangdai.calc.R;
import com.google.android.gms.oss.licenses.OssLicensesMenuActivity;

/**
 * @author 30415
 */
public class AboutFragment extends Fragment {
    private final CustomTabsIntent webIntent = new CustomTabsIntent.Builder().setShowTitle(true).build();

    public static AboutFragment newInstance() {
        return new AboutFragment();
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_about, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        init(view);
    }

    @SuppressLint("SetTextI18n")
    private void init(View view) {
        view.findViewById(R.id.about_rate).setOnClickListener(v -> webIntent.launchUrl(requireContext(), Uri.parse("https://play.google.com/store/apps/details?id=com.yangdai.calc")));
        view.findViewById(R.id.about_share).setOnClickListener(v -> {
            Intent sendIntent = new Intent(Intent.ACTION_SEND);
            sendIntent.setType("text/plain");
            sendIntent.putExtra(Intent.EXTRA_TEXT, getString(R.string.shareContent));
            startActivity(Intent.createChooser(sendIntent, getString(R.string.app_name)));
        });
        view.findViewById(R.id.about_github).setOnClickListener(v -> webIntent.launchUrl(requireContext(), Uri.parse("https://github.com/YangDai-Github/Multi-Calculator-Android")));
        view.findViewById(R.id.about_email).setOnClickListener(v -> {
            Uri uri = Uri.parse("mailto:dy15800837435@gmail.com");
            Intent email = new Intent(Intent.ACTION_SENDTO, uri);
            email.putExtra(Intent.EXTRA_SUBJECT, "Feedback");
            startActivity(Intent.createChooser(email, "Feedback (E-mail)"));
        });
        view.findViewById(R.id.about_privacy_policy).setOnClickListener(v -> webIntent.launchUrl(requireContext(), Uri.parse("https://github.com/YangDai2003/Multi-Calculator-Android/blob/master/PRIVACY_POLICY.md")));
        TextView textView = view.findViewById(R.id.about_app_version);
        textView.setOnLongClickListener(v -> {
            Toast.makeText(requireContext(), getString(R.string.thank), Toast.LENGTH_LONG).show();
            return true;
        });
        view.findViewById(R.id.about_app_osl).setOnClickListener(v -> {
            OssLicensesMenuActivity.setActivityTitle(getString(R.string.app_osl));
            startActivity(new Intent(requireContext(), OssLicensesMenuActivity.class));
        });
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                textView.setText(getString(R.string.app_version) + " "
                        + requireContext().getPackageManager().getPackageInfo(requireContext().getPackageName(), PackageManager.PackageInfoFlags.of(0)).versionName);
            } else {
                textView.setText(getString(R.string.app_version) + " "
                        + requireContext().getPackageManager().getPackageInfo(requireContext().getPackageName(), 0).versionName);
            }
        } catch (PackageManager.NameNotFoundException e) {
            textView.setText(getString(R.string.app_version) + " ");
        }
        view.findViewById(R.id.about_app_more).setOnClickListener(v -> webIntent.launchUrl(requireContext(), Uri.parse("https://play.google.com/store/apps/dev?id=7281798021912275557")));
    }
}