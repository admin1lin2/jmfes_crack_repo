package org.greenrobot.eventbus.util;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;

/* loaded from: classes.dex */
public class ErrorDialogFragments {

    /* renamed from: a */
    public static int f13827a;

    /* renamed from: b */
    public static Class<?> f13828b;

    @TargetApi(11)
    public static class Honeycomb extends DialogFragment implements DialogInterface.OnClickListener {
        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            ErrorDialogFragments.m16000b(dialogInterface, i6, getActivity(), getArguments());
        }

        @Override // android.app.DialogFragment
        public Dialog onCreateDialog(Bundle bundle) {
            return ErrorDialogFragments.m15999a(getActivity(), getArguments(), this);
        }
    }

    /* renamed from: a */
    public static Dialog m15999a(Context context, Bundle bundle, DialogInterface.OnClickListener onClickListener) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(bundle.getString("de.greenrobot.eventbus.errordialog.title"));
        builder.setMessage(bundle.getString("de.greenrobot.eventbus.errordialog.message"));
        int i6 = f13827a;
        if (i6 != 0) {
            builder.setIcon(i6);
        }
        builder.setPositiveButton(R.string.ok, onClickListener);
        return builder.create();
    }

    /* renamed from: b */
    public static void m16000b(DialogInterface dialogInterface, int i6, Activity activity, Bundle bundle) {
        Class<?> cls = f13828b;
        if (cls != null) {
            try {
                cls.newInstance();
                throw null;
            } catch (Exception e6) {
                throw new RuntimeException("Event cannot be constructed", e6);
            }
        } else {
            if (!bundle.getBoolean("de.greenrobot.eventbus.errordialog.finish_after_dialog", false) || activity == null) {
                return;
            }
            activity.finish();
        }
    }
}
