package com.example.pz2_gibadullin_pr25107;

import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;


final class NavHelper {
    private NavHelper() { }

    static void wire(final Activity activity, final int active) {
        wireItem(activity, R.id.nav_home, R.id.nav_home_icon, active);
        wireItem(activity, R.id.nav_workouts, R.id.nav_workouts_icon, active);
        wireItem(activity, R.id.nav_stats, R.id.nav_stats_icon, active);
        wireItem(activity, R.id.nav_profile, R.id.nav_profile_icon, active);
    }

    private static void wireItem(final Activity activity, int containerId, int iconId, int active) {
        View container = activity.findViewById(containerId);
        ImageView icon = activity.findViewById(iconId);
        if (container == null || icon == null) return;
        icon.setAlpha(containerId == active ? 1f : 0.45f);
        container.setOnClickListener(v -> {
            Class<?> target = null;
            if (containerId == R.id.nav_home) target = QuickInfoActivity.class;
            else if (containerId == R.id.nav_workouts) target = TrainerActivity.class;
            else if (containerId == R.id.nav_stats) target = StatsActivity.class;
            else if (containerId == R.id.nav_profile) target = ExerciseActivity.class;
            if (target != null && !(activity.getClass().equals(target))) {
                activity.startActivity(new android.content.Intent(activity, target));
            }
        });
    }
}
