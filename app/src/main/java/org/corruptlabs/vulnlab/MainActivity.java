package org.corruptlabs.vulnlab;

import android.text.TextWatcher;

import android.text.Editable;

import android.content.ClipData;

import android.content.ClipboardManager;

import android.media.AudioManager;
import android.media.ToneGenerator;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.net.Uri;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.Bundle;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.graphics.Color;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import android.graphics.drawable.GradientDrawable;
import java.util.*;

public class MainActivity extends Activity {

    private static final int BG = Color.rgb(12, 16, 25);
    private static final int CARD = Color.rgb(25, 33, 47);
    private static final int MUTED = Color.rgb(145, 160, 180);
    private static final int GREEN = Color.rgb(80, 200, 150);
    private static final int WHITE = Color.WHITE;

    private final String[] modes = {
        "Beginner", "Intermediate", "Advanced", "Research"
    };

    private final String[] sections = {
        "Stage 0 — Setup & Baseline Recon",
        "Stage 1 — Manifest-Level Component Attacks",
        "Stage 2 — Deep Links / App Links",
        "Stage 3 — Runtime-Registered (Non-Manifest) Receivers",
        "Stage 4 — Content Providers & FileProvider Sharing",
        "Stage 5 — WebView Surface",
        "Stage 6 — Third-Party SDK Review",
        "Stage 7 — Native Library CVE Matching",
        "Stage 8 — Deserialization & Dynamic Code Loading",
        "Stage 9 — Fuzz It Yourself",
        "Stage 10 — Pivot Off the Client (Backend APIs)",
        "Stage 11 — IPC / Binder Fuzzing",
        "Stage 12 — Cross-App Component Confusion / Task Hijacking",
        "Stage 13 — Preload / Library-Loading Hijacking",
        "Stage 14 — Side-Channel / Race Conditions (TOCTOU)",
        "Stage 15 — OS / Framework-Level Bugs",
        "Stage 16 — Social Engineering / Physical Access Adjuncts",
        "Stage 17 — Loop Back: Deeper Fuzzing Campaigns",
        "Reference — Quick-Reference: Full Tool Index",
        "Reference — Severity Reality-Check & Reporting Notes"
    };

    private final String[] descriptions = {
        "Prepare the Android testing environment and establish a reproducible baseline.",
        "Inspect exported activities, services, receivers, and other manifest declarations.",
        "Trace deep-link handling, URL validation, and Android App Link behavior.",
        "Investigate dynamically registered broadcast receivers and their exposure.",
        "Review provider permissions, URI grants, and file-sharing boundaries.",
        "Assess WebView settings, JavaScript bridges, navigation, and URL handling.",
        "Inventory third-party SDKs and assess their security-relevant behavior.",
        "Identify native libraries and validate whether reported CVEs are applicable.",
        "Investigate unsafe deserialization and dynamic code-loading paths.",
        "Build controlled fuzz tests and analyze crashes and unexpected behavior.",
        "Inspect application API traffic and validate server-side authorization.",
        "Study Binder interfaces and perform controlled IPC input testing.",
        "Investigate cross-app task behavior and component-confusion scenarios.",
        "Review library loading and preload-related trust boundaries.",
        "Study timing-sensitive behavior, shared state, and TOCTOU conditions.",
        "Research Android OS and framework vulnerabilities in isolated environments.",
        "Evaluate physical-access and social-engineering assumptions safely.",
        "Run deeper fuzzing campaigns and turn findings into reproducible reports.",
        "A reference collection of tools and commands used throughout the curriculum.",
        "A reference for severity assessment, evidence quality, and reporting."
    };

    private final String[][] flags = {
        {"HC4{baseline_recon_complete}", "HC4{baseline_recon_intermediate_verified}", "HC4{baseline_recon_advanced_verified}", "HC4{baseline_recon_research_verified}"},
        {"HC4{manifest_scout_found_the_gate}", "HC4{exported_intent_no_longer_hidden}", "HC4{component_trust_boundary_cracked}", "HC4{android_surface_mapped_beyond_manifest}"},
        {"HC4{stage02_deeplink_route_beginner}", "HC4{stage02_deeplink_route_intermediate}", "HC4{stage02_deeplink_route_advanced}", "HC4{stage02_deeplink_route_research}"},
        {"HC4{stage03_runtime_receiver_beginner}", "HC4{stage03_runtime_receiver_intermediate}", "HC4{stage03_runtime_receiver_advanced}", "HC4{stage03_runtime_receiver_research}"},
        {"HC4{stage04_provider_boundary_beginner}", "HC4{stage04_provider_boundary_intermediate}", "HC4{stage04_provider_boundary_advanced}", "HC4{stage04_provider_boundary_research}"},
        {"HC4{stage05_webview_surface_beginner}", "HC4{stage05_webview_surface_intermediate}", "HC4{stage05_webview_surface_advanced}", "HC4{stage05_webview_surface_research}"},
        {"HC4{stage06_sdk_inventory_beginner}", "HC4{stage06_sdk_inventory_intermediate}", "HC4{stage06_sdk_inventory_advanced}", "HC4{stage06_sdk_inventory_research}"},
        {"HC4{stage07_native_cve_match_beginner}", "HC4{stage07_native_cve_match_intermediate}", "HC4{stage07_native_cve_match_advanced}", "HC4{stage07_native_cve_match_research}"},
        {"HC4{stage08_dynamic_loading_beginner}", "HC4{stage08_dynamic_loading_intermediate}", "HC4{stage08_dynamic_loading_advanced}", "HC4{stage08_dynamic_loading_research}"},
        {"HC4{stage09_bounded_fuzzing_beginner}", "HC4{stage09_bounded_fuzzing_intermediate}", "HC4{stage09_bounded_fuzzing_advanced}", "HC4{stage09_bounded_fuzzing_research}"},
        {"HC4{stage10_backend_authorization_beginner}", "HC4{stage10_backend_authorization_intermediate}", "HC4{stage10_backend_authorization_advanced}", "HC4{stage10_backend_authorization_research}"},
        {"HC4{stage11_binder_interface_beginner}", "HC4{stage11_binder_interface_intermediate}", "HC4{stage11_binder_interface_advanced}", "HC4{stage11_binder_interface_research}"},
        {"HC4{stage12_task_hijacking_beginner}", "HC4{stage12_task_hijacking_intermediate}", "HC4{stage12_task_hijacking_advanced}", "HC4{stage12_task_hijacking_research}"},
        {"HC4{stage13_library_loading_beginner}", "HC4{stage13_library_loading_intermediate}", "HC4{stage13_library_loading_advanced}", "HC4{stage13_library_loading_research}"},
        {"HC4{stage14_toctou_race_beginner}", "HC4{stage14_toctou_race_intermediate}", "HC4{stage14_toctou_race_advanced}", "HC4{stage14_toctou_race_research}"},
        {"HC4{stage15_framework_research_beginner}", "HC4{stage15_framework_research_intermediate}", "HC4{stage15_framework_research_advanced}", "HC4{stage15_framework_research_research}"},
        {"HC4{stage16_physical_access_model_beginner}", "HC4{stage16_physical_access_model_intermediate}", "HC4{stage16_physical_access_model_advanced}", "HC4{stage16_physical_access_model_research}"},
        {"HC4{stage17_deep_fuzzing_beginner}", "HC4{stage17_deep_fuzzing_intermediate}", "HC4{stage17_deep_fuzzing_advanced}", "HC4{stage17_deep_fuzzing_research}"},
        {"", "", "", ""},
        {"", "", "", ""}
    };

    private final String[] objectives = {
        "Complete the baseline reconnaissance exercise.",
        "Inspect the lab application's manifest and identify its exported components.",
        "Trace a supplied deep link and document how its input is handled.",
        "Inspect a controlled runtime receiver and identify its registration behavior.",
        "Review a lab ContentProvider and identify its access-control boundary.",
        "Inspect a lab WebView configuration and identify risky settings.",
        "Inventory the supplied SDK list and identify one security-relevant dependency.",
        "Inspect the supplied native-library inventory and validate one CVE match.",
        "Review a controlled dynamic-loading example and identify its trust boundary.",
        "Run a bounded fuzzing exercise against the supplied local test target.",
        "Inspect the supplied API request and identify an authorization check.",
        "Inspect the supplied Binder interface description and identify its inputs.",
        "Analyze a controlled two-app task and component interaction scenario.",
        "Review a simulated library-loading configuration and identify its risk.",
        "Analyze a controlled timing scenario and identify the shared-state race.",
        "Review a framework vulnerability case study and validate its prerequisites.",
        "Complete a safe physical-access threat-model exercise.",
        "Create a reproducible test plan for a deeper fuzzing campaign.",
        "Use the tool index to identify tools relevant to a selected exercise.",
        "Assess a sample finding and produce a defensible severity rationale."
    };

    private final String[] hints = {
        "Start with adb devices, adb shell getprop, and package inventory. Record the device model, Android version, ABI, and target package.",
        "Use a dedicated lab APK. Inspect AndroidManifest.xml and verify component exposure with controlled tests.",
        "Inspect intent filters and test only the supplied lab deep links.",
        "Use a controlled test application and inspect receiver registration and exported behavior.",
        "Review provider authorities, permissions, URI grants, and path configuration.",
        "Inspect WebSettings, JavaScript interfaces, URL loading, and SSL error handling.",
        "Identify SDK names and versions, then verify advisories and reachable vulnerable code.",
        "Check ABI, library version, patch status, and whether the vulnerable code path is reachable.",
        "Trace where data comes from and whether loaded code is trusted and integrity-checked.",
        "Keep fuzzing local and bounded. Record inputs, crashes, logs, and reproducibility.",
        "Compare client-side behavior with server-side authorization decisions.",
        "Map Binder methods, argument types, caller identity, and permission checks.",
        "Use two controlled apps and document task affinity and intent behavior.",
        "Inspect the library search path and trust assumptions in the supplied scenario.",
        "Repeat the timing test and record whether the race is reproducible.",
        "Confirm affected versions, device prerequisites, patch state, and exploitability.",
        "Use a written threat model and a simulated scenario; do not target real people.",
        "Preserve seeds, environment details, logs, and minimized test cases.",
        "Choose tools based on the specific task and record why each is appropriate.",
        "Separate demonstrated impact from assumptions and unsupported claims."
    };

    private SharedPreferences prefs;
    private LinearLayout root;
    private String selectedMode = "Beginner";

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        prefs = getSharedPreferences("hc4lab_progress", MODE_PRIVATE);
        selectedMode = prefs.getString("selected_mode", "Beginner");
        showDashboard();
    }

    private int dp(float value) {
        return (int)(value * getResources().getDisplayMetrics().density);
    }

    private GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(radius));
        return d;
    }

    private TextView label(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        if (bold) t.setTypeface(null, Typeface.BOLD);
        return t;
    }

    private void addSpace(LinearLayout parent, int height) {
        View v = new View(this);
        parent.addView(v, new LinearLayout.LayoutParams(1, dp(height)));
    }

    private void addHeading(LinearLayout parent, String value) {
        TextView t = label(value, 18, WHITE, true);
        t.setPadding(0, dp(18), 0, dp(12));
        parent.addView(t);
    }

    private void showDashboard() {
        ScrollView scroll = new ScrollView(this);
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(28), dp(20), dp(30));
        root.setBackgroundColor(BG);
        scroll.addView(root);
        setContentView(scroll);

        TextView brand = label("HC4Lab", 32, WHITE, true);
        root.addView(brand);

        TextView subtitle = label(
            "ANDROID SECURITY TRAINING PLATFORM",
            11, MUTED, true
        );
        subtitle.setPadding(0, dp(5), 0, dp(18));
        root.addView(subtitle);

        LinearLayout hero = new LinearLayout(this);
        hero.setOrientation(LinearLayout.VERTICAL);
        hero.setPadding(dp(16), dp(16), dp(16), dp(16));
        hero.setBackground(shape(Color.rgb(28, 48, 58), 16));
        root.addView(hero);

        hero.addView(label("Learn. Investigate. Validate.", 19, WHITE, true));
        TextView heroText = label(
            "Complete practical Android security exercises, discover flags, and build reproducible research skills.",
            13, Color.rgb(195, 210, 220), false
        );
        heroText.setPadding(0, dp(8), 0, 0);
        hero.addView(heroText);

        addHeading(root, "Training difficulty");

        Spinner spinner = new Spinner(this);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
            this, android.R.layout.simple_spinner_item, modes
        );
        adapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        );
        spinner.setAdapter(adapter);
        spinner.setBackground(shape(CARD, 12));
        spinner.setSelection(Math.max(0, Arrays.asList(modes).indexOf(selectedMode)));
        root.addView(spinner);

        android.widget.Switch soundSwitch = new android.widget.Switch(this);
        soundSwitch.setText("Victory sound");
        soundSwitch.setTextColor(WHITE);
        soundSwitch.setChecked(prefs.getBoolean("success_sound", true));
        soundSwitch.setOnCheckedChangeListener((button, checked) ->
            prefs.edit().putBoolean("success_sound", checked).apply()
        );
        root.addView(soundSwitch);

        Button aboutButton = new Button(this);
        aboutButton.setText("ABOUT THE CREATOR  //  honest_corrupt");
        root.addView(aboutButton);
        aboutButton.setOnClickListener(v -> showAbout());

        TextView modeInfo = label("", 13, MUTED, false);
        modeInfo.setPadding(dp(3), dp(10), dp(3), dp(8));
        root.addView(modeInfo);
        updateModeInfo(modeInfo);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> p, View v, int position, long id) {
                selectedMode = modes[position];
                prefs.edit().putString("selected_mode", selectedMode).apply();
                updateModeInfo(modeInfo);
            }
            @Override
            public void onNothingSelected(AdapterView<?> p) {}
        });

        addHeading(root, "Your progress");

        int completed = countCompleted();
        TextView progressText = label(
            completed + " / 18 stages completed",
            14, WHITE, true
        );
        root.addView(progressText);

        ProgressBar progress = new ProgressBar(
            this, null, android.R.attr.progressBarStyleHorizontal
        );
        progress.setMax(18);
        progress.setProgress(completed);
        progress.setProgressTintList(
            android.content.res.ColorStateList.valueOf(GREEN)
        );
        LinearLayout.LayoutParams pp = new LinearLayout.LayoutParams(-1, dp(8));
        pp.setMargins(0, dp(12), 0, dp(10));
        root.addView(progress, pp);

        addHeading(root, "Continue your path");

        int next = firstIncompleteStage();
        if (next >= 0 && next < 18) {
            addActionCard(
                root,
                "Continue — Stage " + next,
                sections[next],
                "Open the next incomplete stage",
                () -> showStage(next)
            );
        } else if (next < 0) {
            addActionCard(
                root, "Curriculum completed",
                "All sections have been marked complete.",
                "Review the curriculum",
                () -> showCurriculum()
            );
        }

        addHeading(root, "Full curriculum");

        for (int i = 0; i < sections.length; i++) {
            final int index = i;
            String status = isCompleted(i)
                ? "COMPLETED" : (i < 18 ? "OPEN" : "REFERENCE");
            addActionCard(
                root,
                sections[i],
                descriptions[i],
                status + "  •  TAP TO OPEN",
                () -> {
                    if (index < 18) {
                        if (index == 0 || isCompleted(index - 1)) {
                            showStage(index);
                        } else {
                            Toast.makeText(
                                MainActivity.this,
                                "Complete the previous stage first.",
                                Toast.LENGTH_SHORT
                            ).show();
                        }
                    } else {
                        showReference(index);
                    }
                }
            );
        }

        TextView footer = label(
            "HC4Lab • Authorized lab environments only",
            11, MUTED, false
        );
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(0, dp(24), 0, 0);
        root.addView(footer);
    }

    private void updateModeInfo(TextView info) {
        String value;
        switch (selectedMode) {
            case "Intermediate":
                value = "Less guidance. More independent investigation and evidence analysis.";
                break;
            case "Advanced":
                value = "Minimal hints. Focus on validation, reproducibility, and impact.";
                break;
            case "Research":
                value = "Open-ended research workflow with emphasis on test design and technical reporting.";
                break;
            default:
                value = "Step-by-step explanations, terminology, and guided exercises.";
        }
        info.setText(value);
    }

    private String progressKey(int index) {
        return "section_" + index + "_" + selectedMode.toLowerCase(Locale.ROOT);
    }

    private boolean isCompleted(int index) {
        String key = progressKey(index);

        if (prefs.contains(key)) {
            return prefs.getBoolean(key, false);
        }

        String oldKey = "section_" + index;
        if (index < 18 && prefs.getBoolean(oldKey, false)) {
            prefs.edit()
                .putBoolean(key, true)
                .remove(oldKey)
                .apply();
            return true;
        }

        return false;
    }

    private int countCompleted() {
        int count = 0;
        for (int i = 0; i < 18; i++) {
            if (isCompleted(i)) count++;
        }
        return count;
    }

    private int firstIncompleteStage() {
        for (int i = 0; i < 18; i++) {
            if (!isCompleted(i)) return i;
        }
        return -1;
    }

    private void addActionCard(
        LinearLayout parent, String title, String description,
        String status, Runnable action
    ) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(15), dp(13), dp(15), dp(13));
        card.setBackground(shape(CARD, 14));

        LinearLayout.LayoutParams cp = new LinearLayout.LayoutParams(-1, -2);
        cp.setMargins(0, 0, 0, dp(9));
        parent.addView(card, cp);

        card.addView(label(title, 14, WHITE, true));

        TextView desc = label(description, 12, MUTED, false);
        desc.setPadding(0, dp(6), 0, dp(8));
        card.addView(desc);

        card.addView(label(status, 10, GREEN, true));
        card.setOnClickListener(v -> action.run());
    }

    private void showStage(int index) {
        LinearLayout page = newPage();
        addBack(page);

        page.addView(label("STAGE " + index, 12, GREEN, true));
        TextView title = label(sections[index], 23, WHITE, true);
        title.setPadding(0, dp(10), 0, dp(12));
        page.addView(title);

        addPanel(page, "MISSION BRIEF", descriptions[index]);
        addPanel(page, "OBJECTIVE", objectives[index]);

        String modeHint = hints[index];
        if ("Beginner".equals(selectedMode)) {
            addPanel(page, "GUIDED HINT", modeHint);
        } else if ("Intermediate".equals(selectedMode)) {
            addPanel(page, "HINT", "Try the exercise independently first. " + modeHint);
        } else if ("Advanced".equals(selectedMode)) {
            addPanel(page, "RESEARCH NOTE", "Validate the behavior and preserve evidence. " + modeHint);
        } else {
            addPanel(page, "RESEARCH DIRECTION", "Design a reproducible experiment. " + modeHint);
        }

        addPanel(page, "LAB STATUS",
            "This stage's full practical target and verification workflow are being implemented. " +
            "Do not treat reading this page as completing the exercise."
        );

        addHeading(page, "Flag submission");

        EditText flagInput = new EditText(this);
        flagInput.setSingleLine(true);
        flagInput.setTextColor(WHITE);
        flagInput.setHintTextColor(MUTED);
        flagInput.setHint("Enter discovered flag");
        flagInput.setPadding(dp(12), dp(12), dp(12), dp(12));
        flagInput.setBackground(shape(CARD, 10));
        page.addView(flagInput);

        TextView feedback = label("", 13, MUTED, false);
        feedback.setPadding(0, dp(10), 0, dp(8));
        page.addView(feedback);

        Button submit = new Button(this);
        submit.setText("SUBMIT FLAG");
        page.addView(submit);

        submit.setOnClickListener(v -> {
            String submitted = flagInput.getText().toString().trim();
            int modeIndex = Arrays.asList(modes).indexOf(selectedMode);
            if (modeIndex < 0) {
                feedback.setText("Invalid difficulty selection.");
                return;
            }

            String expected = flags[index][modeIndex];

            if (expected.length() == 0) {
                feedback.setTextColor(Color.rgb(245, 185, 90));
                feedback.setText(
                    "Flag validation for this stage is not implemented yet. " +
                    "This stage cannot be completed by submitting a guessed flag."
                );
                return;
            }

            if (expected.equals(submitted)) {
                prefs.edit().putBoolean(progressKey(index), true).apply();
                feedback.setTextColor(GREEN);
                feedback.setText("Correct flag. Stage completed!");
                submit.setEnabled(false);

                String celebrationKey = "final_celebration_shown_" +
                    selectedMode.toLowerCase(Locale.ROOT);

                if (countCompleted() == 18 &&
                    !prefs.getBoolean(celebrationKey, false)) {
                    prefs.edit().putBoolean(celebrationKey, true).apply();
                    playFinalVictorySound();
                    showFinalVictory();
                } else {
                    playSuccessSound();
                }

                Button next = new Button(this);
                next.setText("NEXT STAGE");
                page.addView(next);
                next.setOnClickListener(view -> {
                    if (index + 1 < 18) showStage(index + 1);
                    else showDashboard();
                });
            } else {
                feedback.setTextColor(Color.rgb(245, 105, 105));
                feedback.setText("Incorrect flag. Review the objective and try again.");
            }
        });
    }


    private void showAbout() {
        LinearLayout page = newPage();
        addBack(page);
        page.addView(label("ABOUT THE CREATOR", 12, GREEN, true));

        TextView name = label("SOYAM ARYA", 29, WHITE, true);
        name.setPadding(0, dp(8), 0, dp(2));
        page.addView(name);
        page.addView(label("aka honest_corrupt", 17, GREEN, true));
        addSpace(page, 8);

        addPanel(page, "ANDROID SECURITY RESEARCHER  •  CREATOR OF HC4LAB",
            "An independent, self-taught Android security researcher focused on " +
            "reverse engineering, mobile application penetration testing, and " +
            "vulnerability discovery. With 7 published CVEs, including 2 cited " +
            "by CISA-ADP, I've researched security flaws in PhonePe, Airtel, " +
            "Meesho, Groww, Moovit, and Chess.com. I built HC4Lab to help curious " +
            "minds explore Android security, learn offensive techniques, and " +
            "think like real-world security researchers.");

        addPanel(page, "THE MINDSET",
            "Break the surface. Understand the system. Secure what matters.");

        addLinkButton(page, "GITHUB  //  honestcorrupt",
            "https://github.com/honestcorrupt");
        addLinkButton(page, "RESEARCH PORTFOLIO",
            "https://honestcorrupt.github.io/my-website");
        addLinkButton(page, "FIND ME ON LINKEDIN",
            "https://www.google.com/search?q=Soyam+Arya+LinkedIn");
    }

    private void addLinkButton(LinearLayout page, String title, String url) {
        Button b = new Button(this);
        b.setText(title);
        page.addView(b);
        b.setOnClickListener(v -> openExternal(url));
    }

    private void openExternal(String url) {
        try {
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
        } catch (Exception e) {
            Toast.makeText(this, "Unable to open link.", Toast.LENGTH_SHORT).show();
        }
    }

    private void showFinalVictory() {
        LinearLayout panel = new LinearLayout(this);
        panel.setOrientation(LinearLayout.VERTICAL);
        panel.setPadding(dp(22), dp(24), dp(22), dp(20));
        panel.setBackground(shape(Color.rgb(5, 18, 13), 20));

        TextView system = label("HC4LAB  //  SYSTEM MESSAGE", 11, GREEN, true);
        system.setGravity(Gravity.CENTER);
        panel.addView(system);

        TextView access = label("ACCESS GRANTED", 28,
            Color.rgb(75, 255, 145), true);
        access.setGravity(Gravity.CENTER);
        access.setPadding(0, dp(18), 0, dp(4));
        panel.addView(access);

        TextView congrats = label("YOU DID IT, HACKER!", 20, WHITE, true);
        congrats.setGravity(Gravity.CENTER);
        panel.addView(congrats);

        TextView count = label("18 / 18 STAGES COMPLETED  •  " +
            selectedMode.toUpperCase(Locale.ROOT), 11,
            Color.rgb(160, 220, 180), true);
        count.setGravity(Gravity.CENTER);
        count.setPadding(0, dp(12), 0, dp(18));
        panel.addView(count);

        View line = new View(this);
        line.setBackgroundColor(Color.rgb(38, 105, 65));
        panel.addView(line, new LinearLayout.LayoutParams(-1, dp(1)));

        TextView creator = label("SOYAM ARYA", 24, WHITE, true);
        creator.setGravity(Gravity.CENTER);
        creator.setPadding(0, dp(18), 0, dp(2));
        panel.addView(creator);

        TextView handle = label("aka honest_corrupt", 16, GREEN, true);
        handle.setGravity(Gravity.CENTER);
        panel.addView(handle);

        TextView role = label("CREATOR OF HC4LAB", 10, MUTED, true);
        role.setGravity(Gravity.CENTER);
        role.setPadding(0, dp(4), 0, dp(14));
        panel.addView(role);

        TextView message = label(
            "Congratulations! You completed the entire lab. Curiosity brought " +
            "you here; persistence got you through. Keep learning, keep testing, " +
            "and use your skills responsibly.",
            14, Color.rgb(215, 235, 222), false);
        message.setGravity(Gravity.CENTER);
        panel.addView(message);

        TextView motto = label(
            "KEEP HACKING. KEEP LEARNING. KEEP BREAKING LIMITS.",
            10, GREEN, true);
        motto.setGravity(Gravity.CENTER);
        motto.setPadding(0, dp(16), 0, dp(12));
        panel.addView(motto);

        addLinkButton(panel, "FIND ME ON LINKEDIN  ↗",
            "https://www.google.com/search?q=Soyam+Arya+LinkedIn");

        Button close = new Button(this);
        close.setText("RETURN TO HC4LAB");
        panel.addView(close);

        AlertDialog dialog = new AlertDialog.Builder(this)
            .setView(panel).create();

        close.setOnClickListener(v -> {
            dialog.dismiss();
            showDashboard();
        });

        dialog.show();
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawableResource(
                android.R.color.transparent);
            dialog.getWindow().setLayout(
                getResources().getDisplayMetrics().widthPixels - dp(28),
                android.view.WindowManager.LayoutParams.WRAP_CONTENT);
        }
    }

    // Original synthesized electronic victory sequence.
    private void playFinalVictorySound() {
        if (!prefs.getBoolean("success_sound", true)) return;

        new Thread(() -> {
            AudioTrack track = null;
            try {
                final int rate = 44100;
                final int duration = 2450;
                final int length = rate * duration / 1000;
                short[] pcm = new short[length];
                double[] notes = {523.25, 659.25, 783.99, 1046.50, 1318.51};

                for (int i = 0; i < length; i++) {
                    double t = (double) i / rate;
                    double value = 0.0;
                    double env;

                    if (t < 0.28) {
                        env = Math.min(1.0, t / 0.025) * Math.exp(-t * 2.0);
                        value += 0.42 * env *
                            Math.sin(2.0 * Math.PI * (180.0 + 780.0 * t) * t);
                    }

                    for (int n = 0; n < notes.length; n++) {
                        double start = 0.22 + n * 0.19;
                        double local = t - start;
                        if (local >= 0 && local < 1.35) {
                            env = Math.min(1.0, local / 0.018) *
                                Math.exp(-local * (1.35 + n * 0.10));
                            value += (0.20 / (1.0 + n * 0.12)) * env *
                                Math.sin(2.0 * Math.PI * notes[n] * t);
                            value += 0.055 * env *
                                Math.sin(2.0 * Math.PI * notes[n] * 2.01 * t);
                        }
                    }

                    if (t >= 1.35 && t < 2.35) {
                        double local = t - 1.35;
                        env = Math.exp(-local * 3.0);
                        value += 0.20 * env *
                            (Math.sin(2.0 * Math.PI * 1046.5 * t) +
                             0.45 * Math.sin(2.0 * Math.PI * 1568.0 * t));
                        value += 0.12 * Math.exp(-local * 10.0) *
                            Math.sin(2.0 * Math.PI *
                            (95.0 + 35.0 * Math.exp(-local * 8.0)) * t);
                    }

                    value = Math.max(-0.92, Math.min(0.92, value));
                    pcm[i] = (short) (value * 32767.0);
                }

                track = new AudioTrack(AudioManager.STREAM_MUSIC, rate,
                    AudioFormat.CHANNEL_OUT_MONO,
                    AudioFormat.ENCODING_PCM_16BIT,
                    pcm.length * 2, AudioTrack.MODE_STATIC);
                track.write(pcm, 0, pcm.length);
                track.play();
                Thread.sleep(duration + 150L);
            } catch (Exception ignored) {
            } finally {
                if (track != null) {
                    try { track.stop(); } catch (Exception ignored) { }
                    track.release();
                }
            }
        }).start();
    }

    private void showReference(int index) {
        LinearLayout page = newPage();
        addBack(page);

        if (index == 18) {
            showArsenal(page);
        } else if (index == 19) {
            showReportRoom(page);
        } else {
            page.addView(label("REFERENCE MODULE", 12, GREEN, true));
            page.addView(label(sections[index], 22, WHITE, true));
            addPanel(page, "OVERVIEW", descriptions[index]);
        }
    }

    private String[][] getArsenalTools() {
        return new String[][] {
            {"APK ANALYSIS", "ADB",
                "Android Debug Bridge. Install APKs, inspect packages, launch components and collect logs.",
                "sudo apt install adb",
                "adb devices\nadb shell pm list packages",
                "STAGES 0–17"},
            {"APK ANALYSIS", "APKTool",
                "Decode APK resources, inspect the manifest and rebuild application packages.",
                "sudo apt install apktool",
                "apktool d target.apk -o target_decoded",
                "STAGES 0–6"},
            {"APK ANALYSIS", "JADX",
                "Decompile DEX bytecode into readable Java-like source for tracing application logic.",
                "sudo apt install jadx",
                "jadx -d target_jadx target.apk",
                "STAGES 0–8"},
            {"APK ANALYSIS", "MobSF",
                "Automated mobile application static and dynamic security analysis.",
                "docker pull opensecurity/mobile-security-framework-mobsf",
                "docker run -it --rm -p 8000:8000 opensecurity/mobile-security-framework-mobsf",
                "STAGES 0–8"},
            {"DYNAMIC ANALYSIS", "Frida",
                "Dynamic instrumentation framework for observing and testing application behavior at runtime.",
                "python3 -m pip install frida-tools",
                "frida-ps -U\nfrida-trace -U -f com.example.training -i '*'",
                "STAGES 2–16"},
            {"DYNAMIC ANALYSIS", "Objection",
                "Runtime mobile exploration toolkit built on Frida. Useful for inspecting app behavior and configuration.",
                "python3 -m pip install objection",
                "objection -g com.example.training explore",
                "STAGES 1–8"},
            {"DYNAMIC ANALYSIS", "Drozer",
                "Android security assessment framework for examining exposed application components. Check compatibility before installation.",
                "Use the official project installation instructions.",
                "drozer console connect",
                "STAGES 1–4, 11"},
            {"NATIVE RESEARCH", "Ghidra",
                "Disassembler and decompiler for native libraries. Use it to inspect functions, control flow and binary behavior.",
                "Download from https://ghidra-sre.org/",
                "Open Ghidra → New Project → Import File → Select the .so library",
                "STAGES 7–9, 13–15"},
            {"NATIVE RESEARCH", "ELF Utilities",
                "strings, nm, readelf and objdump help inspect symbols, metadata, sections and strings in native ELF files.",
                "sudo apt install binutils",
                "readelf -h libtarget.so\nnm -D --defined-only libtarget.so\nstrings libtarget.so",
                "STAGES 7–8, 13"},
            {"FUZZING", "AFL++",
                "Coverage-guided fuzzer for finding unexpected behavior in a harness built for an authorized target.",
                "sudo apt install afl++",
                "afl-fuzz -i input_corpus -o findings -- ./harness @@",
                "STAGES 9, 17"},
            {"FUZZING", "libFuzzer",
                "In-process coverage-guided fuzzing, commonly paired with AddressSanitizer in source-built harnesses.",
                "Use a compatible Clang/LLVM toolchain with libFuzzer support.",
                "./fuzz_target -max_len=4096 corpus_dir/",
                "STAGES 9, 17"},
            {"FUZZING", "AddressSanitizer",
                "Compiler instrumentation that detects memory errors such as out-of-bounds access and use-after-free.",
                "Install a compatible Clang toolchain.",
                "clang -fsanitize=address -g harness.c -o harness",
                "STAGES 7, 9, 17"},
            {"NETWORK", "Burp Suite",
                "Intercept and inspect HTTP/S traffic from an authorized app test environment.",
                "Download from https://portswigger.net/burp",
                "Configure the test device proxy to your Burp listener.",
                "STAGES 2, 5, 10"},
            {"NETWORK", "mitmproxy",
                "Interactive and scriptable HTTP/S interception proxy for application and API testing.",
                "python3 -m pip install mitmproxy",
                "mitmproxy --listen-port 8080",
                "STAGES 2, 5, 10"},
            {"VULNERABILITY INTELLIGENCE", "NVD / OSV / GitHub Advisories",
                "Research published vulnerabilities and affected package versions. Confirm package identity and version ranges.",
                "Web resources: nvd.nist.gov · osv.dev · github.com/advisories",
                "Search by exact library name, ecosystem and version.",
                "STAGES 7, 8, 15"}
        };
    }

    private void copyReferenceText(String title, String value) {
        ClipboardManager clipboard =
            (ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
        if (clipboard != null) {
            clipboard.setPrimaryClip(ClipData.newPlainText(title, value));
            Toast.makeText(this, "COPIED TO CLIPBOARD", Toast.LENGTH_SHORT).show();
        }
    }

    private Button referenceButton(String text) {
        Button button = new Button(this);
        button.setText(text);
        button.setTextColor(GREEN);
        button.setTextSize(12);
        button.setAllCaps(false);
        button.setBackground(shape(CARD, 10));
        return button;
    }

    private void addToolCard(LinearLayout parent, String[] tool) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(14), dp(13), dp(14), dp(13));
        card.setBackground(shape(CARD, 13));

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(-1, -2);
        params.setMargins(0, 0, 0, dp(12));
        parent.addView(card, params);

        card.addView(label("// " + tool[0], 10, GREEN, true));
        card.addView(label(tool[1], 19, WHITE, true));
        addSpace(card, 5);
        card.addView(label(tool[2], 13,
            Color.rgb(205, 216, 228), false));
        addSpace(card, 9);
        card.addView(label("INSTALL / SETUP", 10, GREEN, true));
        TextView install = label(tool[3], 12, WHITE, false);
        install.setTextIsSelectable(true);
        install.setPadding(dp(9), dp(8), dp(9), dp(8));
        install.setBackground(shape(BG, 8));
        card.addView(install);
        addSpace(card, 7);
        card.addView(label("EXAMPLE", 10, GREEN, true));
        TextView example = label(tool[4], 12,
            Color.rgb(190, 235, 205), false);
        example.setTextIsSelectable(true);
        example.setPadding(dp(9), dp(8), dp(9), dp(8));
        example.setBackground(shape(BG, 8));
        card.addView(example);
        addSpace(card, 7);

        LinearLayout footer = new LinearLayout(this);
        footer.setGravity(Gravity.CENTER_VERTICAL);
        footer.setOrientation(LinearLayout.HORIZONTAL);
        card.addView(footer);

        TextView stages = label(tool[5], 10, MUTED, true);
        footer.addView(stages, new LinearLayout.LayoutParams(0, -2, 1));

        Button copy = referenceButton("COPY EXAMPLE");
        footer.addView(copy);
        copy.setOnClickListener(v ->
            copyReferenceText(tool[1] + " example", tool[4]));
    }

    private void populateArsenal(LinearLayout container, String query) {
        container.removeAllViews();
        String[][] tools = getArsenalTools();
        String q = query == null ? "" : query.trim().toLowerCase(Locale.ROOT);
        int shown = 0;

        for (String[] tool : tools) {
            String searchable = (tool[0] + " " + tool[1] + " " +
                tool[2] + " " + tool[5]).toLowerCase(Locale.ROOT);
            if (!searchable.contains(q)) continue;
            addToolCard(container, tool);
            shown++;
        }

        if (shown == 0) {
            addPanel(container, "NO MATCHES",
                "No tools matched your search. Try another tool name or category.");
        }
    }

    private void showArsenal(LinearLayout page) {
        page.addView(label("HC4LAB // FIELD EQUIPMENT", 11, GREEN, true));
        page.addView(label("THE ARSENAL", 27, WHITE, true));
        page.addView(label("TOOLS ARE ONLY AS GOOD AS THE RESEARCHER USING THEM.",
            11, MUTED, true));
        addSpace(page, 10);
        addPanel(page, "MISSION BRIEF",
            "A practical reference library for Android security research. " +
            "Find a tool, understand its purpose, copy an example and follow its official documentation.");
        EditText search = new EditText(this);
        search.setSingleLine(true);
        search.setTextColor(WHITE);
        search.setHintTextColor(MUTED);
        search.setHint("SEARCH TOOLS / CATEGORIES...");
        search.setTextSize(14);
        search.setPadding(dp(13), dp(9), dp(13), dp(9));
        search.setBackground(shape(CARD, 10));
        page.addView(search);
        addSpace(page, 12);

        LinearLayout results = new LinearLayout(this);
        results.setOrientation(LinearLayout.VERTICAL);
        page.addView(results);
        populateArsenal(results, "");

        search.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(
                CharSequence s, int start, int count, int after) { }
            @Override public void onTextChanged(
                CharSequence s, int start, int before, int count) {
                populateArsenal(results, s.toString());
            }
            @Override public void afterTextChanged(Editable e) { }
        });

        addPanel(page, "RESEARCH RULE",
            "Use these tools only on applications and systems you own or are explicitly authorized to assess. " +
            "Installation commands may vary by distribution and tool version. Consult official documentation before use.");
    }

    private void addReportSection(LinearLayout parent,
                                  String number,
                                  String heading,
                                  String body) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(14), dp(12), dp(14), dp(12));
        card.setBackground(shape(CARD, 12));
        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(-1, -2);
        params.setMargins(0, 0, 0, dp(10));
        parent.addView(card, params);

        card.addView(label(number + " // " + heading.toUpperCase(Locale.ROOT),
            11, GREEN, true));
        TextView content = label(body, 13,
            Color.rgb(210, 220, 232), false);
        content.setPadding(0, dp(8), 0, 0);
        content.setTextIsSelectable(true);
        card.addView(content);
    }

    private String getReportTemplate() {
        return "HC4LAB // ANDROID SECURITY REPORT\n" +
            "Report ID: [REPORT-ID]\n" +
            "Researcher: [NAME / HANDLE]\n" +
            "Date: [DATE]\n\n" +
            "1. EXECUTIVE SUMMARY\n[Short summary of the finding and impact]\n\n" +
            "2. SCOPE AND TARGET\n[App name, package, version, Android version, test device, authorization]\n\n" +
            "3. VULNERABILITY DETAILS\n[Title, CWE, severity, affected component, root cause]\n\n" +
            "4. ATTACK SURFACE AND DISCOVERY\n[Relevant HC4Lab stages and investigation path]\n\n" +
            "5. REPRODUCTION STEPS\n[Numbered, repeatable steps in the authorized environment]\n\n" +
            "6. EVIDENCE\n[Logs, screenshots, source references, traces and expected vs actual behavior]\n\n" +
            "7. IMPACT AND ATTACK REQUIREMENTS\n[Attacker prerequisites, victim interaction, confidentiality, integrity, availability]\n\n" +
            "8. REMEDIATION\n[Root-cause fix and defense-in-depth recommendations]\n\n" +
            "9. REFERENCES\n[CWE, OWASP MASVS/MSTG, CVE/advisories, vendor documentation]\n\n" +
            "10. DISCLOSURE STATUS\n[Vendor contact, timeline, response and disclosure permission]\n";
    }

    private void showReportRoom(LinearLayout page) {
        page.addView(label("HC4LAB // INTELLIGENCE ARCHIVE", 11, GREEN, true));
        page.addView(label("THE REPORT ROOM", 26, WHITE, true));
        page.addView(label("PROVE IT. DOCUMENT IT. REPORT IT.", 11, MUTED, true));
        addSpace(page, 10);

        addPanel(page, "TRAINING CASE // HC4-ANDROID-001",
            "Fictional example for learning report structure. " +
            "This is not a real CVE, vendor disclosure or official Hack The Box report.");

        addReportSection(page, "01", "Executive Summary",
            "A fictional Android application named Example Wallet 1.4.2 exposes a diagnostics activity to other apps. " +
            "The activity returns internal diagnostic information without verifying the caller. " +
            "A second untrusted application can invoke the exported component and retrieve information intended to remain private.");

        addReportSection(page, "02", "Target & Scope",
            "Application: Example Wallet (fictional)\n" +
            "Package: com.example.trainingwallet\n" +
            "Version: 1.4.2\n" +
            "Environment: Dedicated test emulator\n" +
            "Authorization: Researcher's own deliberately vulnerable training build\n" +
            "Scope: Android application component and diagnostic data handling.");

        addReportSection(page, "03", "Finding Details",
            "Title: Exported Diagnostics Activity Discloses Internal Information\n" +
            "Suggested weakness class: CWE-926 — Improper Export of Android Application Components\n" +
            "Illustrative severity: Medium, subject to the actual sensitivity of exposed data and attacker prerequisites.\n" +
            "Affected component: com.example.trainingwallet/.DiagnosticsActivity\n" +
            "Root cause: The activity is externally reachable and does not enforce an appropriate caller authorization check.");

        addReportSection(page, "04", "Discovery Path",
            "HC4Lab Stage 0: Decode the training APK and review its manifest.\n" +
            "HC4Lab Stage 1: Identify the exported activity and inspect its permission requirements.\n" +
            "JADX: Trace the activity's intent handling and the code that constructs its diagnostic response.\n" +
            "Validation: Reproduce only against the deliberately vulnerable training build.");

        addReportSection(page, "05", "Reproduction",
            "1. Install the fictional training APK on the test emulator.\n" +
            "2. Inspect the package manifest and identify the diagnostics activity.\n" +
            "3. From the authorized test environment, invoke the component:\n\n" +
            "adb shell am start -n com.example.trainingwallet/.DiagnosticsActivity\n\n" +
            "4. Observe whether diagnostic information is displayed or returned without an authorization check.\n" +
            "5. Record the actual output and compare it with the intended access policy.\n\n" +
            "This command is an illustrative reproduction for the fictional package only.");

        addReportSection(page, "06", "Evidence to Attach",
            "Evidence A: Manifest excerpt showing the component's exported state.\n" +
            "Evidence B: JADX source excerpt showing missing caller authorization.\n" +
            "Evidence C: Emulator screenshot of the activity response.\n" +
            "Evidence D: Relevant logcat output with timestamps.\n" +
            "Evidence E: Expected behavior versus observed behavior.\n\n" +
            "Never fabricate screenshots, logs, source excerpts or test results.");

        addReportSection(page, "07", "Impact Assessment",
            "An installed application able to invoke the exported activity may obtain diagnostic information exposed by the component. " +
            "The actual impact depends on the sensitivity of that information and the permissions or protections surrounding it. " +
            "This example demonstrates information disclosure, not remote code execution. " +
            "Do not label a finding RCE without evidence of code execution in the relevant security context.");

        addReportSection(page, "08", "Remediation",
            "Set android:exported=\"false\" when external access is unnecessary.\n" +
            "If external access is required, enforce a suitable permission and validate the caller and requested operation.\n" +
            "Do not return secrets or sensitive diagnostic data to untrusted callers.\n" +
            "Add regression tests for component exposure and authorization.");

        addReportSection(page, "09", "References",
            "CWE-926: https://cwe.mitre.org/data/definitions/926.html\n" +
            "OWASP MASVS: https://mas.owasp.org/MASVS/\n" +
            "OWASP MASTG: https://mas.owasp.org/MASTG/\n" +
            "Android security guidance: https://developer.android.com/privacy-and-security");

        addReportSection(page, "10", "Researcher Notes",
            "A strong report is reproducible, scoped, evidence-based and honest about limitations. " +
            "Separate confirmed behavior from assumptions. State clearly what you could and could not demonstrate.");

        Button copy = referenceButton("COPY REUSABLE REPORT TEMPLATE");
        LinearLayout.LayoutParams copyParams =
            new LinearLayout.LayoutParams(-1, -2);
        copyParams.setMargins(0, dp(4), 0, dp(12));
        page.addView(copy, copyParams);
        copy.setOnClickListener(v ->
            copyReferenceText("HC4Lab report template", getReportTemplate()));

        addPanel(page, "REPORT QUALITY CHECKLIST",
            "Before submission, verify:\n" +
            "• The target is in scope and testing was authorized.\n" +
            "• Steps reproduce the issue from a clean state.\n" +
            "• Evidence supports every technical claim.\n" +
            "• Severity matches demonstrated impact.\n" +
            "• Remediation addresses the root cause.\n" +
            "• Sensitive data and unrelated user information are removed.");
    }

    private LinearLayout newPage() {
        ScrollView scroll = new ScrollView(this);
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(20), dp(25), dp(20), dp(30));
        page.setBackgroundColor(BG);
        scroll.addView(page);
        setContentView(scroll);
        return page;
    }

    private void addBack(LinearLayout page) {
        Button back = new Button(this);
        back.setText("← BACK TO CURRICULUM");
        page.addView(back);
        back.setOnClickListener(v -> showDashboard());
        addSpace(page, 18);
    }

    private void addPanel(LinearLayout parent, String heading, String body) {
        LinearLayout panel = new LinearLayout(this);
        panel.setOrientation(LinearLayout.VERTICAL);
        panel.setPadding(dp(15), dp(13), dp(15), dp(13));
        panel.setBackground(shape(CARD, 13));

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, -2);
        params.setMargins(0, 0, 0, dp(10));
        parent.addView(panel, params);

        panel.addView(label(heading, 11, GREEN, true));
        TextView content = label(body, 13, Color.rgb(210, 220, 232), false);
        content.setPadding(0, dp(8), 0, 0);
        panel.addView(content);
    }

    private void showCurriculum() {
        showDashboard();
    }

    private void playSuccessSound() {
        if (!prefs.getBoolean("success_sound", true)) return;

        new Thread(() -> {
            ToneGenerator tone = null;
            try {
                tone = new ToneGenerator(AudioManager.STREAM_MUSIC, 80);
                tone.startTone(ToneGenerator.TONE_PROP_BEEP, 120);
                Thread.sleep(150);
                tone.startTone(ToneGenerator.TONE_PROP_ACK, 180);
                Thread.sleep(210);
                tone.startTone(ToneGenerator.TONE_PROP_ACK, 250);
                Thread.sleep(270);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                if (tone != null) tone.release();
            }
        }).start();
    }

}
