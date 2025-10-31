package com.google.android.material.badge;

import android.content.Context;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.material.badge.BadgeState;
import com.google.android.material.internal.ParcelableSparseArray;

/* renamed from: com.google.android.material.badge.b */
/* loaded from: classes.dex */
public class C1542b {

    /* renamed from: a */
    public static final boolean f7106a = false;

    /* renamed from: a */
    public static void m8608a(C1541a c1541a, View view, FrameLayout frameLayout) {
        m8612e(c1541a, view, frameLayout);
        if (c1541a.m8602h() != null) {
            c1541a.m8602h().setForeground(c1541a);
        } else {
            if (f7106a) {
                throw new IllegalArgumentException("Trying to reference null customBadgeParent");
            }
            view.getOverlay().add(c1541a);
        }
    }

    /* renamed from: b */
    public static SparseArray<C1541a> m8609b(Context context, ParcelableSparseArray parcelableSparseArray) {
        SparseArray<C1541a> sparseArray = new SparseArray<>(parcelableSparseArray.size());
        for (int i6 = 0; i6 < parcelableSparseArray.size(); i6++) {
            int keyAt = parcelableSparseArray.keyAt(i6);
            BadgeState.State state = (BadgeState.State) parcelableSparseArray.valueAt(i6);
            if (state == null) {
                throw new IllegalArgumentException("BadgeDrawable's savedState cannot be null");
            }
            sparseArray.put(keyAt, C1541a.m8583d(context, state));
        }
        return sparseArray;
    }

    /* renamed from: c */
    public static ParcelableSparseArray m8610c(SparseArray<C1541a> sparseArray) {
        ParcelableSparseArray parcelableSparseArray = new ParcelableSparseArray();
        for (int i6 = 0; i6 < sparseArray.size(); i6++) {
            int keyAt = sparseArray.keyAt(i6);
            C1541a valueAt = sparseArray.valueAt(i6);
            if (valueAt == null) {
                throw new IllegalArgumentException("badgeDrawable cannot be null");
            }
            parcelableSparseArray.put(keyAt, valueAt.m8606l());
        }
        return parcelableSparseArray;
    }

    /* renamed from: d */
    public static void m8611d(C1541a c1541a, View view) {
        if (c1541a == null) {
            return;
        }
        if (f7106a || c1541a.m8602h() != null) {
            c1541a.m8602h().setForeground(null);
        } else {
            view.getOverlay().remove(c1541a);
        }
    }

    /* renamed from: e */
    public static void m8612e(C1541a c1541a, View view, FrameLayout frameLayout) {
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        c1541a.setBounds(rect);
        c1541a.m8599B(view, frameLayout);
    }

    /* renamed from: f */
    public static void m8613f(Rect rect, float f6, float f7, float f8, float f9) {
        rect.set((int) (f6 - f8), (int) (f7 - f9), (int) (f6 + f8), (int) (f7 + f9));
    }
}
