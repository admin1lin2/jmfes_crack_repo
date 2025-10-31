package androidx.core.widget;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.icu.text.DecimalFormatSymbols;
import android.os.Build;
import android.text.Editable;
import android.text.PrecomputedText;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.PasswordTransformationMethod;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.core.text.C0611o;
import androidx.core.util.C0622h;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* renamed from: androidx.core.widget.t */
/* loaded from: classes.dex */
public final class C0828t {

    /* renamed from: androidx.core.widget.t$a */
    static class a {
        /* renamed from: a */
        static boolean m4286a(TextView textView) {
            return textView.getIncludeFontPadding();
        }

        /* renamed from: b */
        static int m4287b(TextView textView) {
            return textView.getMaxLines();
        }

        /* renamed from: c */
        static int m4288c(TextView textView) {
            return textView.getMinLines();
        }
    }

    /* renamed from: androidx.core.widget.t$b */
    static class b {
        /* renamed from: a */
        static Drawable[] m4289a(TextView textView) {
            return textView.getCompoundDrawablesRelative();
        }

        /* renamed from: b */
        static int m4290b(View view) {
            return view.getLayoutDirection();
        }

        /* renamed from: c */
        static int m4291c(View view) {
            return view.getTextDirection();
        }

        /* renamed from: d */
        static Locale m4292d(TextView textView) {
            return textView.getTextLocale();
        }

        /* renamed from: e */
        static void m4293e(TextView textView, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
            textView.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        }

        /* renamed from: f */
        static void m4294f(TextView textView, int i6, int i7, int i8, int i9) {
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(i6, i7, i8, i9);
        }

        /* renamed from: g */
        static void m4295g(TextView textView, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        }

        /* renamed from: h */
        static void m4296h(View view, int i6) {
            view.setTextDirection(i6);
        }
    }

    /* renamed from: androidx.core.widget.t$c */
    static class c {
        /* renamed from: a */
        static int m4297a(TextView textView) {
            int breakStrategy;
            breakStrategy = textView.getBreakStrategy();
            return breakStrategy;
        }

        /* renamed from: b */
        static ColorStateList m4298b(TextView textView) {
            ColorStateList compoundDrawableTintList;
            compoundDrawableTintList = textView.getCompoundDrawableTintList();
            return compoundDrawableTintList;
        }

        /* renamed from: c */
        static PorterDuff.Mode m4299c(TextView textView) {
            PorterDuff.Mode compoundDrawableTintMode;
            compoundDrawableTintMode = textView.getCompoundDrawableTintMode();
            return compoundDrawableTintMode;
        }

        /* renamed from: d */
        static int m4300d(TextView textView) {
            int hyphenationFrequency;
            hyphenationFrequency = textView.getHyphenationFrequency();
            return hyphenationFrequency;
        }

        /* renamed from: e */
        static void m4301e(TextView textView, int i6) {
            textView.setBreakStrategy(i6);
        }

        /* renamed from: f */
        static void m4302f(TextView textView, ColorStateList colorStateList) {
            textView.setCompoundDrawableTintList(colorStateList);
        }

        /* renamed from: g */
        static void m4303g(TextView textView, PorterDuff.Mode mode) {
            textView.setCompoundDrawableTintMode(mode);
        }

        /* renamed from: h */
        static void m4304h(TextView textView, int i6) {
            textView.setHyphenationFrequency(i6);
        }
    }

    /* renamed from: androidx.core.widget.t$d */
    static class d {
        /* renamed from: a */
        static DecimalFormatSymbols m4305a(Locale locale) {
            DecimalFormatSymbols decimalFormatSymbols;
            decimalFormatSymbols = DecimalFormatSymbols.getInstance(locale);
            return decimalFormatSymbols;
        }
    }

    /* renamed from: androidx.core.widget.t$e */
    static class e {
        /* renamed from: a */
        static String[] m4306a(DecimalFormatSymbols decimalFormatSymbols) {
            String[] digitStrings;
            digitStrings = decimalFormatSymbols.getDigitStrings();
            return digitStrings;
        }

        /* renamed from: b */
        static PrecomputedText.Params m4307b(TextView textView) {
            PrecomputedText.Params textMetricsParams;
            textMetricsParams = textView.getTextMetricsParams();
            return textMetricsParams;
        }

        /* renamed from: c */
        static void m4308c(TextView textView, int i6) {
            textView.setFirstBaselineToTopHeight(i6);
        }
    }

    /* renamed from: androidx.core.widget.t$f */
    private static class f implements ActionMode.Callback {

        /* renamed from: a */
        private final ActionMode.Callback f3585a;

        /* renamed from: b */
        private final TextView f3586b;

        /* renamed from: c */
        private Class<?> f3587c;

        /* renamed from: d */
        private Method f3588d;

        /* renamed from: e */
        private boolean f3589e;

        /* renamed from: f */
        private boolean f3590f = false;

        f(ActionMode.Callback callback, TextView textView) {
            this.f3585a = callback;
            this.f3586b = textView;
        }

        /* renamed from: a */
        private Intent m4309a() {
            return new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain");
        }

        /* renamed from: b */
        private Intent m4310b(ResolveInfo resolveInfo, TextView textView) {
            Intent putExtra = m4309a().putExtra("android.intent.extra.PROCESS_TEXT_READONLY", !m4312e(textView));
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            return putExtra.setClassName(activityInfo.packageName, activityInfo.name);
        }

        /* renamed from: c */
        private List<ResolveInfo> m4311c(Context context, PackageManager packageManager) {
            ArrayList arrayList = new ArrayList();
            if (!(context instanceof Activity)) {
                return arrayList;
            }
            for (ResolveInfo resolveInfo : packageManager.queryIntentActivities(m4309a(), 0)) {
                if (m4313f(resolveInfo, context)) {
                    arrayList.add(resolveInfo);
                }
            }
            return arrayList;
        }

        /* renamed from: e */
        private boolean m4312e(TextView textView) {
            return (textView instanceof Editable) && textView.onCheckIsTextEditor() && textView.isEnabled();
        }

        /* renamed from: f */
        private boolean m4313f(ResolveInfo resolveInfo, Context context) {
            int checkSelfPermission;
            if (context.getPackageName().equals(resolveInfo.activityInfo.packageName)) {
                return true;
            }
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            if (!activityInfo.exported) {
                return false;
            }
            String str = activityInfo.permission;
            if (str == null) {
                return true;
            }
            checkSelfPermission = context.checkSelfPermission(str);
            return checkSelfPermission == 0;
        }

        /* renamed from: g */
        private void m4314g(Menu menu) {
            Context context = this.f3586b.getContext();
            PackageManager packageManager = context.getPackageManager();
            if (!this.f3590f) {
                this.f3590f = true;
                try {
                    Class<?> cls = Class.forName("com.android.internal.view.menu.MenuBuilder");
                    this.f3587c = cls;
                    this.f3588d = cls.getDeclaredMethod("removeItemAt", Integer.TYPE);
                    this.f3589e = true;
                } catch (ClassNotFoundException | NoSuchMethodException unused) {
                    this.f3587c = null;
                    this.f3588d = null;
                    this.f3589e = false;
                }
            }
            try {
                Method declaredMethod = (this.f3589e && this.f3587c.isInstance(menu)) ? this.f3588d : menu.getClass().getDeclaredMethod("removeItemAt", Integer.TYPE);
                for (int size = menu.size() - 1; size >= 0; size--) {
                    MenuItem item = menu.getItem(size);
                    if (item.getIntent() != null && "android.intent.action.PROCESS_TEXT".equals(item.getIntent().getAction())) {
                        declaredMethod.invoke(menu, Integer.valueOf(size));
                    }
                }
                List<ResolveInfo> m4311c = m4311c(context, packageManager);
                for (int i6 = 0; i6 < m4311c.size(); i6++) {
                    ResolveInfo resolveInfo = m4311c.get(i6);
                    menu.add(0, 0, i6 + 100, resolveInfo.loadLabel(packageManager)).setIntent(m4310b(resolveInfo, this.f3586b)).setShowAsAction(1);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
            }
        }

        /* renamed from: d */
        ActionMode.Callback m4315d() {
            return this.f3585a;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            return this.f3585a.onActionItemClicked(actionMode, menuItem);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            return this.f3585a.onCreateActionMode(actionMode, menu);
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode actionMode) {
            this.f3585a.onDestroyActionMode(actionMode);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            m4314g(menu);
            return this.f3585a.onPrepareActionMode(actionMode, menu);
        }
    }

    /* renamed from: a */
    public static Drawable[] m4268a(TextView textView) {
        return b.m4289a(textView);
    }

    /* renamed from: b */
    public static int m4269b(TextView textView) {
        return textView.getPaddingTop() - textView.getPaint().getFontMetricsInt().top;
    }

    /* renamed from: c */
    public static int m4270c(TextView textView) {
        return textView.getPaddingBottom() + textView.getPaint().getFontMetricsInt().bottom;
    }

    /* renamed from: d */
    public static int m4271d(TextView textView) {
        return a.m4287b(textView);
    }

    /* renamed from: e */
    private static int m4272e(TextDirectionHeuristic textDirectionHeuristic) {
        if (textDirectionHeuristic == TextDirectionHeuristics.FIRSTSTRONG_RTL || textDirectionHeuristic == TextDirectionHeuristics.FIRSTSTRONG_LTR) {
            return 1;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.ANYRTL_LTR) {
            return 2;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.LTR) {
            return 3;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.RTL) {
            return 4;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.LOCALE) {
            return 5;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.FIRSTSTRONG_LTR) {
            return 6;
        }
        return textDirectionHeuristic == TextDirectionHeuristics.FIRSTSTRONG_RTL ? 7 : 1;
    }

    /* renamed from: f */
    private static TextDirectionHeuristic m4273f(TextView textView) {
        if (textView.getTransformationMethod() instanceof PasswordTransformationMethod) {
            return TextDirectionHeuristics.LTR;
        }
        if (Build.VERSION.SDK_INT >= 28 && (textView.getInputType() & 15) == 3) {
            byte directionality = Character.getDirectionality(e.m4306a(d.m4305a(b.m4292d(textView)))[0].codePointAt(0));
            return (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
        }
        boolean z5 = b.m4290b(textView) == 1;
        switch (b.m4291c(textView)) {
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            default:
                if (!z5) {
                    break;
                } else {
                    break;
                }
        }
        return TextDirectionHeuristics.LTR;
    }

    /* renamed from: g */
    public static C0611o.a m4274g(TextView textView) {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 28) {
            return new C0611o.a(e.m4307b(textView));
        }
        C0611o.a.C3514a c3514a = new C0611o.a.C3514a(new TextPaint(textView.getPaint()));
        if (i6 >= 23) {
            c3514a.m3338b(c.m4297a(textView));
            c3514a.m3339c(c.m4300d(textView));
        }
        c3514a.m3340d(m4273f(textView));
        return c3514a.m3337a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: h */
    public static void m4275h(TextView textView, ColorStateList colorStateList) {
        C0622h.m3361f(textView);
        if (Build.VERSION.SDK_INT >= 24) {
            c.m4302f(textView, colorStateList);
        } else if (textView instanceof InterfaceC0816h0) {
            ((InterfaceC0816h0) textView).setSupportCompoundDrawablesTintList(colorStateList);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: i */
    public static void m4276i(TextView textView, PorterDuff.Mode mode) {
        C0622h.m3361f(textView);
        if (Build.VERSION.SDK_INT >= 24) {
            c.m4303g(textView, mode);
        } else if (textView instanceof InterfaceC0816h0) {
            ((InterfaceC0816h0) textView).setSupportCompoundDrawablesTintMode(mode);
        }
    }

    /* renamed from: j */
    public static void m4277j(TextView textView, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        b.m4293e(textView, drawable, drawable2, drawable3, drawable4);
    }

    /* renamed from: k */
    public static void m4278k(TextView textView, int i6) {
        C0622h.m3358c(i6);
        if (Build.VERSION.SDK_INT >= 28) {
            e.m4308c(textView, i6);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i7 = a.m4286a(textView) ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i6 > Math.abs(i7)) {
            textView.setPadding(textView.getPaddingLeft(), i6 + i7, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    /* renamed from: l */
    public static void m4279l(TextView textView, int i6) {
        C0622h.m3358c(i6);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i7 = a.m4286a(textView) ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i6 > Math.abs(i7)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i6 - i7);
        }
    }

    /* renamed from: m */
    public static void m4280m(TextView textView, int i6) {
        C0622h.m3358c(i6);
        if (i6 != textView.getPaint().getFontMetricsInt(null)) {
            textView.setLineSpacing(i6 - r0, 1.0f);
        }
    }

    /* renamed from: n */
    public static void m4281n(TextView textView, C0611o c0611o) {
        PrecomputedText precomputedText;
        if (Build.VERSION.SDK_INT >= 29) {
            precomputedText = c0611o.m3331b();
        } else {
            boolean m3332a = m4274g(textView).m3332a(c0611o.m3330a());
            precomputedText = c0611o;
            if (!m3332a) {
                throw new IllegalArgumentException("Given text can not be applied to TextView.");
            }
        }
        textView.setText(precomputedText);
    }

    /* renamed from: o */
    public static void m4282o(TextView textView, int i6) {
        if (Build.VERSION.SDK_INT >= 23) {
            textView.setTextAppearance(i6);
        } else {
            textView.setTextAppearance(textView.getContext(), i6);
        }
    }

    /* renamed from: p */
    public static void m4283p(TextView textView, C0611o.a aVar) {
        int i6 = Build.VERSION.SDK_INT;
        b.m4296h(textView, m4272e(aVar.m3335d()));
        if (i6 >= 23) {
            textView.getPaint().set(aVar.m3336e());
            c.m4301e(textView, aVar.m3333b());
            c.m4304h(textView, aVar.m3334c());
        } else {
            float textScaleX = aVar.m3336e().getTextScaleX();
            textView.getPaint().set(aVar.m3336e());
            if (textScaleX == textView.getTextScaleX()) {
                textView.setTextScaleX((textScaleX / 2.0f) + 1.0f);
            }
            textView.setTextScaleX(textScaleX);
        }
    }

    /* renamed from: q */
    public static ActionMode.Callback m4284q(ActionMode.Callback callback) {
        return (!(callback instanceof f) || Build.VERSION.SDK_INT < 26) ? callback : ((f) callback).m4315d();
    }

    /* renamed from: r */
    public static ActionMode.Callback m4285r(TextView textView, ActionMode.Callback callback) {
        int i6 = Build.VERSION.SDK_INT;
        return (i6 < 26 || i6 > 27 || (callback instanceof f) || callback == null) ? callback : new f(callback, textView);
    }
}
