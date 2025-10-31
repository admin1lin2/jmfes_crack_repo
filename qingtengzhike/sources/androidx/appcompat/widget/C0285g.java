package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.appcompat.widget.C0272c2;
import androidx.core.graphics.C0525a;
import p014c.C1358a;
import p014c.C1360c;
import p014c.C1361d;
import p014c.C1362e;
import p022d.C2348a;

/* renamed from: androidx.appcompat.widget.g */
/* loaded from: classes.dex */
public final class C0285g {

    /* renamed from: b */
    private static final PorterDuff.Mode f1396b = PorterDuff.Mode.SRC_IN;

    /* renamed from: c */
    private static C0285g f1397c;

    /* renamed from: a */
    private C0272c2 f1398a;

    /* renamed from: androidx.appcompat.widget.g$a */
    class a implements C0272c2.f {

        /* renamed from: a */
        private final int[] f1399a = {C1362e.abc_textfield_search_default_mtrl_alpha, C1362e.abc_textfield_default_mtrl_alpha, C1362e.abc_ab_share_pack_mtrl_alpha};

        /* renamed from: b */
        private final int[] f1400b = {C1362e.abc_ic_commit_search_api_mtrl_alpha, C1362e.abc_seekbar_tick_mark_material, C1362e.abc_ic_menu_share_mtrl_alpha, C1362e.abc_ic_menu_copy_mtrl_am_alpha, C1362e.abc_ic_menu_cut_mtrl_alpha, C1362e.abc_ic_menu_selectall_mtrl_alpha, C1362e.abc_ic_menu_paste_mtrl_am_alpha};

        /* renamed from: c */
        private final int[] f1401c = {C1362e.abc_textfield_activated_mtrl_alpha, C1362e.abc_textfield_search_activated_mtrl_alpha, C1362e.abc_cab_background_top_mtrl_alpha, C1362e.abc_text_cursor_material, C1362e.abc_text_select_handle_left_mtrl, C1362e.abc_text_select_handle_middle_mtrl, C1362e.abc_text_select_handle_right_mtrl};

        /* renamed from: d */
        private final int[] f1402d = {C1362e.abc_popup_background_mtrl_mult, C1362e.abc_cab_background_internal_bg, C1362e.abc_menu_hardkey_panel_mtrl_mult};

        /* renamed from: e */
        private final int[] f1403e = {C1362e.abc_tab_indicator_material, C1362e.abc_textfield_search_material};

        /* renamed from: f */
        private final int[] f1404f = {C1362e.abc_btn_check_material, C1362e.abc_btn_radio_material, C1362e.abc_btn_check_material_anim, C1362e.abc_btn_radio_material_anim};

        a() {
        }

        /* renamed from: f */
        private boolean m1225f(int[] iArr, int i6) {
            for (int i7 : iArr) {
                if (i7 == i6) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: g */
        private ColorStateList m1226g(Context context) {
            return m1227h(context, 0);
        }

        /* renamed from: h */
        private ColorStateList m1227h(Context context, int i6) {
            int m1274c = C0292h2.m1274c(context, C1358a.colorControlHighlight);
            return new ColorStateList(new int[][]{C0292h2.f1433b, C0292h2.f1436e, C0292h2.f1434c, C0292h2.f1440i}, new int[]{C0292h2.m1273b(context, C1358a.colorButtonNormal), C0525a.m3055g(m1274c, i6), C0525a.m3055g(m1274c, i6), i6});
        }

        /* renamed from: i */
        private ColorStateList m1228i(Context context) {
            return m1227h(context, C0292h2.m1274c(context, C1358a.colorAccent));
        }

        /* renamed from: j */
        private ColorStateList m1229j(Context context) {
            return m1227h(context, C0292h2.m1274c(context, C1358a.colorButtonNormal));
        }

        /* renamed from: k */
        private ColorStateList m1230k(Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            int i6 = C1358a.colorSwitchThumbNormal;
            ColorStateList m1276e = C0292h2.m1276e(context, i6);
            if (m1276e == null || !m1276e.isStateful()) {
                iArr[0] = C0292h2.f1433b;
                iArr2[0] = C0292h2.m1273b(context, i6);
                iArr[1] = C0292h2.f1437f;
                iArr2[1] = C0292h2.m1274c(context, C1358a.colorControlActivated);
                iArr[2] = C0292h2.f1440i;
                iArr2[2] = C0292h2.m1274c(context, i6);
            } else {
                int[] iArr3 = C0292h2.f1433b;
                iArr[0] = iArr3;
                iArr2[0] = m1276e.getColorForState(iArr3, 0);
                iArr[1] = C0292h2.f1437f;
                iArr2[1] = C0292h2.m1274c(context, C1358a.colorControlActivated);
                iArr[2] = C0292h2.f1440i;
                iArr2[2] = m1276e.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        /* renamed from: l */
        private LayerDrawable m1231l(C0272c2 c0272c2, Context context, int i6) {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i6);
            Drawable m1153j = c0272c2.m1153j(context, C1362e.abc_star_black_48dp);
            Drawable m1153j2 = c0272c2.m1153j(context, C1362e.abc_star_half_black_48dp);
            if ((m1153j instanceof BitmapDrawable) && m1153j.getIntrinsicWidth() == dimensionPixelSize && m1153j.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (BitmapDrawable) m1153j;
                bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                Bitmap createBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                m1153j.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                m1153j.draw(canvas);
                bitmapDrawable = new BitmapDrawable(createBitmap);
                bitmapDrawable2 = new BitmapDrawable(createBitmap);
            }
            bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
            if ((m1153j2 instanceof BitmapDrawable) && m1153j2.getIntrinsicWidth() == dimensionPixelSize && m1153j2.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) m1153j2;
            } else {
                Bitmap createBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(createBitmap2);
                m1153j2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                m1153j2.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(createBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, R.id.background);
            layerDrawable.setId(1, R.id.secondaryProgress);
            layerDrawable.setId(2, R.id.progress);
            return layerDrawable;
        }

        /* renamed from: m */
        private void m1232m(Drawable drawable, int i6, PorterDuff.Mode mode) {
            if (C0327q1.m1416a(drawable)) {
                drawable = drawable.mutate();
            }
            if (mode == null) {
                mode = C0285g.f1396b;
            }
            drawable.setColorFilter(C0285g.m1218e(i6, mode));
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x006d A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0052  */
        @Override // androidx.appcompat.widget.C0272c2.f
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean mo1165a(android.content.Context r7, int r8, android.graphics.drawable.Drawable r9) {
            /*
                r6 = this;
                android.graphics.PorterDuff$Mode r0 = androidx.appcompat.widget.C0285g.m1216a()
                int[] r1 = r6.f1399a
                boolean r1 = r6.m1225f(r1, r8)
                r2 = 1
                r3 = 0
                r4 = -1
                if (r1 == 0) goto L15
                int r8 = p014c.C1358a.colorControlNormal
            L11:
                r1 = r0
            L12:
                r0 = -1
                r5 = 1
                goto L50
            L15:
                int[] r1 = r6.f1401c
                boolean r1 = r6.m1225f(r1, r8)
                if (r1 == 0) goto L20
                int r8 = p014c.C1358a.colorControlActivated
                goto L11
            L20:
                int[] r1 = r6.f1402d
                boolean r1 = r6.m1225f(r1, r8)
                r5 = 16842801(0x1010031, float:2.3693695E-38)
                if (r1 == 0) goto L32
                android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.MULTIPLY
            L2d:
                r1 = r0
                r8 = 16842801(0x1010031, float:2.3693695E-38)
                goto L12
            L32:
                int r1 = p014c.C1362e.abc_list_divider_mtrl_alpha
                if (r8 != r1) goto L47
                r8 = 1109603123(0x42233333, float:40.8)
                int r8 = java.lang.Math.round(r8)
                r1 = 16842800(0x1010030, float:2.3693693E-38)
                r1 = r0
                r5 = 1
                r0 = r8
                r8 = 16842800(0x1010030, float:2.3693693E-38)
                goto L50
            L47:
                int r1 = p014c.C1362e.abc_dialog_material_background
                if (r8 != r1) goto L4c
                goto L2d
            L4c:
                r1 = r0
                r8 = 0
                r0 = -1
                r5 = 0
            L50:
                if (r5 == 0) goto L6d
                boolean r3 = androidx.appcompat.widget.C0327q1.m1416a(r9)
                if (r3 == 0) goto L5c
                android.graphics.drawable.Drawable r9 = r9.mutate()
            L5c:
                int r7 = androidx.appcompat.widget.C0292h2.m1274c(r7, r8)
                android.graphics.PorterDuffColorFilter r7 = androidx.appcompat.widget.C0285g.m1218e(r7, r1)
                r9.setColorFilter(r7)
                if (r0 == r4) goto L6c
                r9.setAlpha(r0)
            L6c:
                return r2
            L6d:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.C0285g.a.mo1165a(android.content.Context, int, android.graphics.drawable.Drawable):boolean");
        }

        @Override // androidx.appcompat.widget.C0272c2.f
        /* renamed from: b */
        public PorterDuff.Mode mo1166b(int i6) {
            if (i6 == C1362e.abc_switch_thumb_material) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        @Override // androidx.appcompat.widget.C0272c2.f
        /* renamed from: c */
        public Drawable mo1167c(C0272c2 c0272c2, Context context, int i6) {
            int i7;
            if (i6 == C1362e.abc_cab_background_top_material) {
                return new LayerDrawable(new Drawable[]{c0272c2.m1153j(context, C1362e.abc_cab_background_internal_bg), c0272c2.m1153j(context, C1362e.abc_cab_background_top_mtrl_alpha)});
            }
            if (i6 == C1362e.abc_ratingbar_material) {
                i7 = C1361d.abc_star_big;
            } else if (i6 == C1362e.abc_ratingbar_indicator_material) {
                i7 = C1361d.abc_star_medium;
            } else {
                if (i6 != C1362e.abc_ratingbar_small_material) {
                    return null;
                }
                i7 = C1361d.abc_star_small;
            }
            return m1231l(c0272c2, context, i7);
        }

        @Override // androidx.appcompat.widget.C0272c2.f
        /* renamed from: d */
        public ColorStateList mo1168d(Context context, int i6) {
            if (i6 == C1362e.abc_edit_text_material) {
                return C2348a.m12577a(context, C1360c.abc_tint_edittext);
            }
            if (i6 == C1362e.abc_switch_track_mtrl_alpha) {
                return C2348a.m12577a(context, C1360c.abc_tint_switch_track);
            }
            if (i6 == C1362e.abc_switch_thumb_material) {
                return m1230k(context);
            }
            if (i6 == C1362e.abc_btn_default_mtrl_shape) {
                return m1229j(context);
            }
            if (i6 == C1362e.abc_btn_borderless_material) {
                return m1226g(context);
            }
            if (i6 == C1362e.abc_btn_colored_material) {
                return m1228i(context);
            }
            if (i6 == C1362e.abc_spinner_mtrl_am_alpha || i6 == C1362e.abc_spinner_textfield_background_material) {
                return C2348a.m12577a(context, C1360c.abc_tint_spinner);
            }
            if (m1225f(this.f1400b, i6)) {
                return C0292h2.m1276e(context, C1358a.colorControlNormal);
            }
            if (m1225f(this.f1403e, i6)) {
                return C2348a.m12577a(context, C1360c.abc_tint_default);
            }
            if (m1225f(this.f1404f, i6)) {
                return C2348a.m12577a(context, C1360c.abc_tint_btn_checkable);
            }
            if (i6 == C1362e.abc_seekbar_thumb_material) {
                return C2348a.m12577a(context, C1360c.abc_tint_seek_thumb);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.C0272c2.f
        /* renamed from: e */
        public boolean mo1169e(Context context, int i6, Drawable drawable) {
            Drawable findDrawableByLayerId;
            int m1274c;
            if (i6 == C1362e.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable findDrawableByLayerId2 = layerDrawable.findDrawableByLayerId(R.id.background);
                int i7 = C1358a.colorControlNormal;
                m1232m(findDrawableByLayerId2, C0292h2.m1274c(context, i7), C0285g.f1396b);
                m1232m(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), C0292h2.m1274c(context, i7), C0285g.f1396b);
                findDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.progress);
                m1274c = C0292h2.m1274c(context, C1358a.colorControlActivated);
            } else {
                if (i6 != C1362e.abc_ratingbar_material && i6 != C1362e.abc_ratingbar_indicator_material && i6 != C1362e.abc_ratingbar_small_material) {
                    return false;
                }
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                m1232m(layerDrawable2.findDrawableByLayerId(R.id.background), C0292h2.m1273b(context, C1358a.colorControlNormal), C0285g.f1396b);
                Drawable findDrawableByLayerId3 = layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress);
                int i8 = C1358a.colorControlActivated;
                m1232m(findDrawableByLayerId3, C0292h2.m1274c(context, i8), C0285g.f1396b);
                findDrawableByLayerId = layerDrawable2.findDrawableByLayerId(R.id.progress);
                m1274c = C0292h2.m1274c(context, i8);
            }
            m1232m(findDrawableByLayerId, m1274c, C0285g.f1396b);
            return true;
        }
    }

    /* renamed from: b */
    public static synchronized C0285g m1217b() {
        C0285g c0285g;
        synchronized (C0285g.class) {
            if (f1397c == null) {
                m1219h();
            }
            c0285g = f1397c;
        }
        return c0285g;
    }

    /* renamed from: e */
    public static synchronized PorterDuffColorFilter m1218e(int i6, PorterDuff.Mode mode) {
        PorterDuffColorFilter m1146l;
        synchronized (C0285g.class) {
            m1146l = C0272c2.m1146l(i6, mode);
        }
        return m1146l;
    }

    /* renamed from: h */
    public static synchronized void m1219h() {
        synchronized (C0285g.class) {
            if (f1397c == null) {
                C0285g c0285g = new C0285g();
                f1397c = c0285g;
                c0285g.f1398a = C0272c2.m1144h();
                f1397c.f1398a.m1159u(new a());
            }
        }
    }

    /* renamed from: i */
    static void m1220i(Drawable drawable, C0304k2 c0304k2, int[] iArr) {
        C0272c2.m1152w(drawable, c0304k2, iArr);
    }

    /* renamed from: c */
    public synchronized Drawable m1221c(Context context, int i6) {
        return this.f1398a.m1153j(context, i6);
    }

    /* renamed from: d */
    synchronized Drawable m1222d(Context context, int i6, boolean z5) {
        return this.f1398a.m1154k(context, i6, z5);
    }

    /* renamed from: f */
    synchronized ColorStateList m1223f(Context context, int i6) {
        return this.f1398a.m1155m(context, i6);
    }

    /* renamed from: g */
    public synchronized void m1224g(Context context) {
        this.f1398a.m1157s(context);
    }
}
