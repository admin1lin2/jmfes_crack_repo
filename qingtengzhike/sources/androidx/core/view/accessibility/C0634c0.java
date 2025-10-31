package androidx.core.view.accessibility;

import android.R;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.os.C0582a;
import androidx.core.view.accessibility.InterfaceC0640f0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p125s.C3310b;

/* renamed from: androidx.core.view.accessibility.c0 */
/* loaded from: classes.dex */
public class C0634c0 {

    /* renamed from: d */
    private static int f3346d;

    /* renamed from: a */
    private final AccessibilityNodeInfo f3347a;

    /* renamed from: b */
    public int f3348b = -1;

    /* renamed from: c */
    private int f3349c = -1;

    /* renamed from: androidx.core.view.accessibility.c0$a */
    public static class a {

        /* renamed from: A */
        public static final a f3350A;

        /* renamed from: B */
        public static final a f3351B;

        /* renamed from: C */
        public static final a f3352C;

        /* renamed from: D */
        public static final a f3353D;

        /* renamed from: E */
        public static final a f3354E;

        /* renamed from: F */
        public static final a f3355F;

        /* renamed from: G */
        public static final a f3356G;

        /* renamed from: H */
        public static final a f3357H;

        /* renamed from: I */
        public static final a f3358I;

        /* renamed from: J */
        public static final a f3359J;

        /* renamed from: K */
        public static final a f3360K;

        /* renamed from: L */
        public static final a f3361L;

        /* renamed from: M */
        public static final a f3362M;

        /* renamed from: N */
        public static final a f3363N;

        /* renamed from: O */
        public static final a f3364O;

        /* renamed from: P */
        public static final a f3365P;

        /* renamed from: Q */
        public static final a f3366Q;

        /* renamed from: e */
        public static final a f3367e = new a(1, null);

        /* renamed from: f */
        public static final a f3368f = new a(2, null);

        /* renamed from: g */
        public static final a f3369g = new a(4, null);

        /* renamed from: h */
        public static final a f3370h = new a(8, null);

        /* renamed from: i */
        public static final a f3371i = new a(16, null);

        /* renamed from: j */
        public static final a f3372j = new a(32, null);

        /* renamed from: k */
        public static final a f3373k = new a(64, null);

        /* renamed from: l */
        public static final a f3374l = new a(128, null);

        /* renamed from: m */
        public static final a f3375m = new a(256, (CharSequence) null, (Class<? extends InterfaceC0640f0.a>) InterfaceC0640f0.b.class);

        /* renamed from: n */
        public static final a f3376n = new a(512, (CharSequence) null, (Class<? extends InterfaceC0640f0.a>) InterfaceC0640f0.b.class);

        /* renamed from: o */
        public static final a f3377o = new a(1024, (CharSequence) null, (Class<? extends InterfaceC0640f0.a>) InterfaceC0640f0.c.class);

        /* renamed from: p */
        public static final a f3378p = new a(2048, (CharSequence) null, (Class<? extends InterfaceC0640f0.a>) InterfaceC0640f0.c.class);

        /* renamed from: q */
        public static final a f3379q = new a(4096, null);

        /* renamed from: r */
        public static final a f3380r = new a(8192, null);

        /* renamed from: s */
        public static final a f3381s = new a(16384, null);

        /* renamed from: t */
        public static final a f3382t = new a(32768, null);

        /* renamed from: u */
        public static final a f3383u = new a(65536, null);

        /* renamed from: v */
        public static final a f3384v = new a(131072, (CharSequence) null, (Class<? extends InterfaceC0640f0.a>) InterfaceC0640f0.g.class);

        /* renamed from: w */
        public static final a f3385w = new a(262144, null);

        /* renamed from: x */
        public static final a f3386x = new a(524288, null);

        /* renamed from: y */
        public static final a f3387y = new a(1048576, null);

        /* renamed from: z */
        public static final a f3388z = new a(2097152, (CharSequence) null, (Class<? extends InterfaceC0640f0.a>) InterfaceC0640f0.h.class);

        /* renamed from: a */
        final Object f3389a;

        /* renamed from: b */
        private final int f3390b;

        /* renamed from: c */
        private final Class<? extends InterfaceC0640f0.a> f3391c;

        /* renamed from: d */
        protected final InterfaceC0640f0 f3392d;

        static {
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction2;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction3;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction4;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction5;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction6;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction7;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction8;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction9;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction10;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction11;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction12;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction13;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction14;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction15;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction16;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction17;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction18;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction19;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction20;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction21;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction22;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction23;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction24;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction25;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction26;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction27;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction28;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction29;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction30;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction31;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction32;
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 23) {
                accessibilityAction32 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN;
                accessibilityAction = accessibilityAction32;
            } else {
                accessibilityAction = null;
            }
            f3350A = new a(accessibilityAction, R.id.accessibilityActionShowOnScreen, null, null, null);
            if (i6 >= 23) {
                accessibilityAction31 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION;
                accessibilityAction2 = accessibilityAction31;
            } else {
                accessibilityAction2 = null;
            }
            f3351B = new a(accessibilityAction2, R.id.accessibilityActionScrollToPosition, null, null, InterfaceC0640f0.e.class);
            if (i6 >= 23) {
                accessibilityAction30 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP;
                accessibilityAction3 = accessibilityAction30;
            } else {
                accessibilityAction3 = null;
            }
            f3352C = new a(accessibilityAction3, R.id.accessibilityActionScrollUp, null, null, null);
            if (i6 >= 23) {
                accessibilityAction29 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT;
                accessibilityAction4 = accessibilityAction29;
            } else {
                accessibilityAction4 = null;
            }
            f3353D = new a(accessibilityAction4, R.id.accessibilityActionScrollLeft, null, null, null);
            if (i6 >= 23) {
                accessibilityAction28 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN;
                accessibilityAction5 = accessibilityAction28;
            } else {
                accessibilityAction5 = null;
            }
            f3354E = new a(accessibilityAction5, R.id.accessibilityActionScrollDown, null, null, null);
            if (i6 >= 23) {
                accessibilityAction27 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT;
                accessibilityAction6 = accessibilityAction27;
            } else {
                accessibilityAction6 = null;
            }
            f3355F = new a(accessibilityAction6, R.id.accessibilityActionScrollRight, null, null, null);
            if (i6 >= 29) {
                accessibilityAction26 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP;
                accessibilityAction7 = accessibilityAction26;
            } else {
                accessibilityAction7 = null;
            }
            f3356G = new a(accessibilityAction7, R.id.accessibilityActionPageUp, null, null, null);
            if (i6 >= 29) {
                accessibilityAction25 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN;
                accessibilityAction8 = accessibilityAction25;
            } else {
                accessibilityAction8 = null;
            }
            f3357H = new a(accessibilityAction8, R.id.accessibilityActionPageDown, null, null, null);
            if (i6 >= 29) {
                accessibilityAction24 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT;
                accessibilityAction9 = accessibilityAction24;
            } else {
                accessibilityAction9 = null;
            }
            f3358I = new a(accessibilityAction9, R.id.accessibilityActionPageLeft, null, null, null);
            if (i6 >= 29) {
                accessibilityAction23 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT;
                accessibilityAction10 = accessibilityAction23;
            } else {
                accessibilityAction10 = null;
            }
            f3359J = new a(accessibilityAction10, R.id.accessibilityActionPageRight, null, null, null);
            if (i6 >= 23) {
                accessibilityAction22 = AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK;
                accessibilityAction11 = accessibilityAction22;
            } else {
                accessibilityAction11 = null;
            }
            f3360K = new a(accessibilityAction11, R.id.accessibilityActionContextClick, null, null, null);
            if (i6 >= 24) {
                accessibilityAction21 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS;
                accessibilityAction12 = accessibilityAction21;
            } else {
                accessibilityAction12 = null;
            }
            f3361L = new a(accessibilityAction12, R.id.accessibilityActionSetProgress, null, null, InterfaceC0640f0.f.class);
            if (i6 >= 26) {
                accessibilityAction20 = AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW;
                accessibilityAction13 = accessibilityAction20;
            } else {
                accessibilityAction13 = null;
            }
            f3362M = new a(accessibilityAction13, R.id.accessibilityActionMoveWindow, null, null, InterfaceC0640f0.d.class);
            if (i6 >= 28) {
                accessibilityAction19 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP;
                accessibilityAction14 = accessibilityAction19;
            } else {
                accessibilityAction14 = null;
            }
            f3363N = new a(accessibilityAction14, R.id.accessibilityActionShowTooltip, null, null, null);
            if (i6 >= 28) {
                accessibilityAction18 = AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP;
                accessibilityAction15 = accessibilityAction18;
            } else {
                accessibilityAction15 = null;
            }
            f3364O = new a(accessibilityAction15, R.id.accessibilityActionHideTooltip, null, null, null);
            if (i6 >= 30) {
                accessibilityAction17 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD;
                accessibilityAction16 = accessibilityAction17;
            } else {
                accessibilityAction16 = null;
            }
            f3365P = new a(accessibilityAction16, R.id.accessibilityActionPressAndHold, null, null, null);
            f3366Q = new a(i6 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null, null);
        }

        public a(int i6, CharSequence charSequence) {
            this(null, i6, charSequence, null, null);
        }

        public a(int i6, CharSequence charSequence, InterfaceC0640f0 interfaceC0640f0) {
            this(null, i6, charSequence, interfaceC0640f0, null);
        }

        private a(int i6, CharSequence charSequence, Class<? extends InterfaceC0640f0.a> cls) {
            this(null, i6, charSequence, null, cls);
        }

        a(Object obj) {
            this(obj, 0, null, null, null);
        }

        a(Object obj, int i6, CharSequence charSequence, InterfaceC0640f0 interfaceC0640f0, Class<? extends InterfaceC0640f0.a> cls) {
            this.f3390b = i6;
            this.f3392d = interfaceC0640f0;
            this.f3389a = obj == null ? new AccessibilityNodeInfo.AccessibilityAction(i6, charSequence) : obj;
            this.f3391c = cls;
        }

        /* renamed from: a */
        public a m3493a(CharSequence charSequence, InterfaceC0640f0 interfaceC0640f0) {
            return new a(null, this.f3390b, charSequence, interfaceC0640f0, this.f3391c);
        }

        /* renamed from: b */
        public int m3494b() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f3389a).getId();
        }

        /* renamed from: c */
        public CharSequence m3495c() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f3389a).getLabel();
        }

        /* renamed from: d */
        public boolean m3496d(View view, Bundle bundle) {
            if (this.f3392d == null) {
                return false;
            }
            Class<? extends InterfaceC0640f0.a> cls = this.f3391c;
            InterfaceC0640f0.a aVar = null;
            if (cls != null) {
                try {
                    InterfaceC0640f0.a newInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    try {
                        newInstance.m3519a(bundle);
                        aVar = newInstance;
                    } catch (Exception e6) {
                        e = e6;
                        aVar = newInstance;
                        Class<? extends InterfaceC0640f0.a> cls2 = this.f3391c;
                        Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: " + (cls2 == null ? "null" : cls2.getName()), e);
                        return this.f3392d.mo3518a(view, aVar);
                    }
                } catch (Exception e7) {
                    e = e7;
                }
            }
            return this.f3392d.mo3518a(view, aVar);
        }

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof a)) {
                return false;
            }
            Object obj2 = this.f3389a;
            Object obj3 = ((a) obj).f3389a;
            return obj2 == null ? obj3 == null : obj2.equals(obj3);
        }

        public int hashCode() {
            Object obj = this.f3389a;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }
    }

    /* renamed from: androidx.core.view.accessibility.c0$b */
    public static class b {

        /* renamed from: a */
        final Object f3393a;

        b(Object obj) {
            this.f3393a = obj;
        }

        /* renamed from: a */
        public static b m3497a(int i6, int i7, boolean z5) {
            return new b(AccessibilityNodeInfo.CollectionInfo.obtain(i6, i7, z5));
        }

        /* renamed from: b */
        public static b m3498b(int i6, int i7, boolean z5, int i8) {
            return new b(AccessibilityNodeInfo.CollectionInfo.obtain(i6, i7, z5, i8));
        }
    }

    /* renamed from: androidx.core.view.accessibility.c0$c */
    public static class c {

        /* renamed from: a */
        final Object f3394a;

        c(Object obj) {
            this.f3394a = obj;
        }

        /* renamed from: a */
        public static c m3499a(int i6, int i7, int i8, int i9, boolean z5, boolean z6) {
            return new c(AccessibilityNodeInfo.CollectionItemInfo.obtain(i6, i7, i8, i9, z5, z6));
        }
    }

    /* renamed from: androidx.core.view.accessibility.c0$d */
    public static class d {

        /* renamed from: a */
        final Object f3395a;

        d(Object obj) {
            this.f3395a = obj;
        }

        /* renamed from: a */
        public static d m3500a(int i6, float f6, float f7, float f8) {
            return new d(AccessibilityNodeInfo.RangeInfo.obtain(i6, f6, f7, f8));
        }
    }

    private C0634c0(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f3347a = accessibilityNodeInfo;
    }

    /* renamed from: A */
    private int m3406A(ClickableSpan clickableSpan, SparseArray<WeakReference<ClickableSpan>> sparseArray) {
        if (sparseArray != null) {
            for (int i6 = 0; i6 < sparseArray.size(); i6++) {
                if (clickableSpan.equals(sparseArray.valueAt(i6).get())) {
                    return sparseArray.keyAt(i6);
                }
            }
        }
        int i7 = f3346d;
        f3346d = i7 + 1;
        return i7;
    }

    /* renamed from: I0 */
    public static C0634c0 m3407I0(AccessibilityNodeInfo accessibilityNodeInfo) {
        return new C0634c0(accessibilityNodeInfo);
    }

    /* renamed from: O */
    public static C0634c0 m3408O() {
        return m3407I0(AccessibilityNodeInfo.obtain());
    }

    /* renamed from: P */
    public static C0634c0 m3409P(View view) {
        return m3407I0(AccessibilityNodeInfo.obtain(view));
    }

    /* renamed from: Q */
    public static C0634c0 m3410Q(C0634c0 c0634c0) {
        return m3407I0(AccessibilityNodeInfo.obtain(c0634c0.f3347a));
    }

    /* renamed from: U */
    private void m3411U(View view) {
        SparseArray<WeakReference<ClickableSpan>> m3420w = m3420w(view);
        if (m3420w != null) {
            ArrayList arrayList = new ArrayList();
            for (int i6 = 0; i6 < m3420w.size(); i6++) {
                if (m3420w.valueAt(i6).get() == null) {
                    arrayList.add(Integer.valueOf(i6));
                }
            }
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                m3420w.remove(((Integer) arrayList.get(i7)).intValue());
            }
        }
    }

    /* renamed from: W */
    private void m3412W(int i6, boolean z5) {
        Bundle m3480s = m3480s();
        if (m3480s != null) {
            int i7 = m3480s.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (~i6);
            if (!z5) {
                i6 = 0;
            }
            m3480s.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i6 | i7);
        }
    }

    /* renamed from: e */
    private void m3413e(ClickableSpan clickableSpan, Spanned spanned, int i6) {
        m3415h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").add(Integer.valueOf(spanned.getSpanStart(clickableSpan)));
        m3415h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY").add(Integer.valueOf(spanned.getSpanEnd(clickableSpan)));
        m3415h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY").add(Integer.valueOf(spanned.getSpanFlags(clickableSpan)));
        m3415h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY").add(Integer.valueOf(i6));
    }

    /* renamed from: g */
    private void m3414g() {
        this.f3347a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        this.f3347a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        this.f3347a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        this.f3347a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
    }

    /* renamed from: h */
    private List<Integer> m3415h(String str) {
        ArrayList<Integer> integerArrayList = this.f3347a.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.f3347a.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    /* renamed from: j */
    private static String m3416j(int i6) {
        if (i6 == 1) {
            return "ACTION_FOCUS";
        }
        if (i6 == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i6) {
            case 4:
                return "ACTION_SELECT";
            case 8:
                return "ACTION_CLEAR_SELECTION";
            case 16:
                return "ACTION_CLICK";
            case 32:
                return "ACTION_LONG_CLICK";
            case 64:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case 128:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case 256:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case 512:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case 1024:
                return "ACTION_NEXT_HTML_ELEMENT";
            case 2048:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case 4096:
                return "ACTION_SCROLL_FORWARD";
            case 8192:
                return "ACTION_SCROLL_BACKWARD";
            case 16384:
                return "ACTION_COPY";
            case 32768:
                return "ACTION_PASTE";
            case 65536:
                return "ACTION_CUT";
            case 131072:
                return "ACTION_SET_SELECTION";
            case 262144:
                return "ACTION_EXPAND";
            case 524288:
                return "ACTION_COLLAPSE";
            case 2097152:
                return "ACTION_SET_TEXT";
            case R.id.accessibilityActionMoveWindow:
                return "ACTION_MOVE_WINDOW";
            case R.id.accessibilityActionImeEnter:
                return "ACTION_IME_ENTER";
            default:
                switch (i6) {
                    case R.id.accessibilityActionShowOnScreen:
                        return "ACTION_SHOW_ON_SCREEN";
                    case R.id.accessibilityActionScrollToPosition:
                        return "ACTION_SCROLL_TO_POSITION";
                    case R.id.accessibilityActionScrollUp:
                        return "ACTION_SCROLL_UP";
                    case R.id.accessibilityActionScrollLeft:
                        return "ACTION_SCROLL_LEFT";
                    case R.id.accessibilityActionScrollDown:
                        return "ACTION_SCROLL_DOWN";
                    case R.id.accessibilityActionScrollRight:
                        return "ACTION_SCROLL_RIGHT";
                    case R.id.accessibilityActionContextClick:
                        return "ACTION_CONTEXT_CLICK";
                    case R.id.accessibilityActionSetProgress:
                        return "ACTION_SET_PROGRESS";
                    default:
                        switch (i6) {
                            case R.id.accessibilityActionShowTooltip:
                                return "ACTION_SHOW_TOOLTIP";
                            case R.id.accessibilityActionHideTooltip:
                                return "ACTION_HIDE_TOOLTIP";
                            case R.id.accessibilityActionPageUp:
                                return "ACTION_PAGE_UP";
                            case R.id.accessibilityActionPageDown:
                                return "ACTION_PAGE_DOWN";
                            case R.id.accessibilityActionPageLeft:
                                return "ACTION_PAGE_LEFT";
                            case R.id.accessibilityActionPageRight:
                                return "ACTION_PAGE_RIGHT";
                            case R.id.accessibilityActionPressAndHold:
                                return "ACTION_PRESS_AND_HOLD";
                            default:
                                return "ACTION_UNKNOWN";
                        }
                }
        }
    }

    /* renamed from: l */
    private boolean m3417l(int i6) {
        Bundle m3480s = m3480s();
        return m3480s != null && (m3480s.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i6) == i6;
    }

    /* renamed from: q */
    public static ClickableSpan[] m3418q(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    /* renamed from: u */
    private SparseArray<WeakReference<ClickableSpan>> m3419u(View view) {
        SparseArray<WeakReference<ClickableSpan>> m3420w = m3420w(view);
        if (m3420w != null) {
            return m3420w;
        }
        SparseArray<WeakReference<ClickableSpan>> sparseArray = new SparseArray<>();
        view.setTag(C3310b.tag_accessibility_clickable_spans, sparseArray);
        return sparseArray;
    }

    /* renamed from: w */
    private SparseArray<WeakReference<ClickableSpan>> m3420w(View view) {
        return (SparseArray) view.getTag(C3310b.tag_accessibility_clickable_spans);
    }

    /* renamed from: z */
    private boolean m3421z() {
        return !m3415h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
    }

    /* renamed from: A0 */
    public void m3422A0(boolean z5) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f3347a.setShowingHintText(z5);
        } else {
            m3412W(4, z5);
        }
    }

    /* renamed from: B */
    public boolean m3423B() {
        return this.f3347a.isAccessibilityFocused();
    }

    /* renamed from: B0 */
    public void m3424B0(View view) {
        this.f3349c = -1;
        this.f3347a.setSource(view);
    }

    /* renamed from: C */
    public boolean m3425C() {
        return this.f3347a.isCheckable();
    }

    /* renamed from: C0 */
    public void m3426C0(View view, int i6) {
        this.f3349c = i6;
        this.f3347a.setSource(view, i6);
    }

    /* renamed from: D */
    public boolean m3427D() {
        return this.f3347a.isChecked();
    }

    /* renamed from: D0 */
    public void m3428D0(CharSequence charSequence) {
        if (C0582a.m3234a()) {
            this.f3347a.setStateDescription(charSequence);
        } else {
            this.f3347a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
        }
    }

    /* renamed from: E */
    public boolean m3429E() {
        return this.f3347a.isClickable();
    }

    /* renamed from: E0 */
    public void m3430E0(CharSequence charSequence) {
        this.f3347a.setText(charSequence);
    }

    /* renamed from: F */
    public boolean m3431F() {
        return this.f3347a.isEnabled();
    }

    /* renamed from: F0 */
    public void m3432F0(View view) {
        if (Build.VERSION.SDK_INT >= 22) {
            this.f3347a.setTraversalAfter(view);
        }
    }

    /* renamed from: G */
    public boolean m3433G() {
        return this.f3347a.isFocusable();
    }

    /* renamed from: G0 */
    public void m3434G0(boolean z5) {
        this.f3347a.setVisibleToUser(z5);
    }

    /* renamed from: H */
    public boolean m3435H() {
        return this.f3347a.isFocused();
    }

    /* renamed from: H0 */
    public AccessibilityNodeInfo m3436H0() {
        return this.f3347a;
    }

    /* renamed from: I */
    public boolean m3437I() {
        return this.f3347a.isLongClickable();
    }

    /* renamed from: J */
    public boolean m3438J() {
        return this.f3347a.isPassword();
    }

    /* renamed from: K */
    public boolean m3439K() {
        return this.f3347a.isScrollable();
    }

    /* renamed from: L */
    public boolean m3440L() {
        return this.f3347a.isSelected();
    }

    /* renamed from: M */
    public boolean m3441M() {
        boolean isShowingHintText;
        if (Build.VERSION.SDK_INT < 26) {
            return m3417l(4);
        }
        isShowingHintText = this.f3347a.isShowingHintText();
        return isShowingHintText;
    }

    /* renamed from: N */
    public boolean m3442N() {
        return this.f3347a.isVisibleToUser();
    }

    /* renamed from: R */
    public boolean m3443R(int i6, Bundle bundle) {
        return this.f3347a.performAction(i6, bundle);
    }

    /* renamed from: S */
    public void m3444S() {
        this.f3347a.recycle();
    }

    /* renamed from: T */
    public boolean m3445T(a aVar) {
        return this.f3347a.removeAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f3389a);
    }

    /* renamed from: V */
    public void m3446V(boolean z5) {
        this.f3347a.setAccessibilityFocused(z5);
    }

    @Deprecated
    /* renamed from: X */
    public void m3447X(Rect rect) {
        this.f3347a.setBoundsInParent(rect);
    }

    /* renamed from: Y */
    public void m3448Y(Rect rect) {
        this.f3347a.setBoundsInScreen(rect);
    }

    /* renamed from: Z */
    public void m3449Z(boolean z5) {
        this.f3347a.setCanOpenPopup(z5);
    }

    /* renamed from: a */
    public void m3450a(int i6) {
        this.f3347a.addAction(i6);
    }

    /* renamed from: a0 */
    public void m3451a0(boolean z5) {
        this.f3347a.setCheckable(z5);
    }

    /* renamed from: b */
    public void m3452b(a aVar) {
        this.f3347a.addAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f3389a);
    }

    /* renamed from: b0 */
    public void m3453b0(boolean z5) {
        this.f3347a.setChecked(z5);
    }

    /* renamed from: c */
    public void m3454c(View view) {
        this.f3347a.addChild(view);
    }

    /* renamed from: c0 */
    public void m3455c0(CharSequence charSequence) {
        this.f3347a.setClassName(charSequence);
    }

    /* renamed from: d */
    public void m3456d(View view, int i6) {
        this.f3347a.addChild(view, i6);
    }

    /* renamed from: d0 */
    public void m3457d0(boolean z5) {
        this.f3347a.setClickable(z5);
    }

    /* renamed from: e0 */
    public void m3458e0(Object obj) {
        this.f3347a.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionInfo) ((b) obj).f3393a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C0634c0)) {
            return false;
        }
        C0634c0 c0634c0 = (C0634c0) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f3347a;
        if (accessibilityNodeInfo == null) {
            if (c0634c0.f3347a != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(c0634c0.f3347a)) {
            return false;
        }
        return this.f3349c == c0634c0.f3349c && this.f3348b == c0634c0.f3348b;
    }

    /* renamed from: f */
    public void m3459f(CharSequence charSequence, View view) {
        if (Build.VERSION.SDK_INT < 26) {
            m3414g();
            m3411U(view);
            ClickableSpan[] m3418q = m3418q(charSequence);
            if (m3418q == null || m3418q.length <= 0) {
                return;
            }
            m3480s().putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY", C3310b.accessibility_action_clickable_span);
            SparseArray<WeakReference<ClickableSpan>> m3419u = m3419u(view);
            for (int i6 = 0; i6 < m3418q.length; i6++) {
                int m3406A = m3406A(m3418q[i6], m3419u);
                m3419u.put(m3406A, new WeakReference<>(m3418q[i6]));
                m3413e(m3418q[i6], (Spanned) charSequence, m3406A);
            }
        }
    }

    /* renamed from: f0 */
    public void m3460f0(Object obj) {
        this.f3347a.setCollectionItemInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionItemInfo) ((c) obj).f3394a);
    }

    /* renamed from: g0 */
    public void m3461g0(CharSequence charSequence) {
        this.f3347a.setContentDescription(charSequence);
    }

    /* renamed from: h0 */
    public void m3462h0(boolean z5) {
        this.f3347a.setEnabled(z5);
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f3347a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    /* renamed from: i */
    public List<a> m3463i() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = this.f3347a.getActionList();
        if (actionList == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int size = actionList.size();
        for (int i6 = 0; i6 < size; i6++) {
            arrayList.add(new a(actionList.get(i6)));
        }
        return arrayList;
    }

    /* renamed from: i0 */
    public void m3464i0(CharSequence charSequence) {
        this.f3347a.setError(charSequence);
    }

    /* renamed from: j0 */
    public void m3465j0(boolean z5) {
        this.f3347a.setFocusable(z5);
    }

    /* renamed from: k */
    public int m3466k() {
        return this.f3347a.getActions();
    }

    /* renamed from: k0 */
    public void m3467k0(boolean z5) {
        this.f3347a.setFocused(z5);
    }

    /* renamed from: l0 */
    public void m3468l0(boolean z5) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f3347a.setHeading(z5);
        } else {
            m3412W(2, z5);
        }
    }

    @Deprecated
    /* renamed from: m */
    public void m3469m(Rect rect) {
        this.f3347a.getBoundsInParent(rect);
    }

    /* renamed from: m0 */
    public void m3470m0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f3347a.setHintText(charSequence);
        } else {
            this.f3347a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY", charSequence);
        }
    }

    /* renamed from: n */
    public void m3471n(Rect rect) {
        this.f3347a.getBoundsInScreen(rect);
    }

    /* renamed from: n0 */
    public void m3472n0(View view) {
        this.f3347a.setLabelFor(view);
    }

    /* renamed from: o */
    public int m3473o() {
        return this.f3347a.getChildCount();
    }

    /* renamed from: o0 */
    public void m3474o0(boolean z5) {
        this.f3347a.setLongClickable(z5);
    }

    /* renamed from: p */
    public CharSequence m3475p() {
        return this.f3347a.getClassName();
    }

    /* renamed from: p0 */
    public void m3476p0(int i6) {
        this.f3347a.setMaxTextLength(i6);
    }

    /* renamed from: q0 */
    public void m3477q0(int i6) {
        this.f3347a.setMovementGranularities(i6);
    }

    /* renamed from: r */
    public CharSequence m3478r() {
        return this.f3347a.getContentDescription();
    }

    /* renamed from: r0 */
    public void m3479r0(CharSequence charSequence) {
        this.f3347a.setPackageName(charSequence);
    }

    /* renamed from: s */
    public Bundle m3480s() {
        return this.f3347a.getExtras();
    }

    /* renamed from: s0 */
    public void m3481s0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f3347a.setPaneTitle(charSequence);
        } else {
            this.f3347a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
        }
    }

    /* renamed from: t */
    public int m3482t() {
        return this.f3347a.getMovementGranularities();
    }

    /* renamed from: t0 */
    public void m3483t0(View view) {
        this.f3348b = -1;
        this.f3347a.setParent(view);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        Rect rect = new Rect();
        m3469m(rect);
        sb.append("; boundsInParent: " + rect);
        m3471n(rect);
        sb.append("; boundsInScreen: " + rect);
        sb.append("; packageName: ");
        sb.append(m3485v());
        sb.append("; className: ");
        sb.append(m3475p());
        sb.append("; text: ");
        sb.append(m3488x());
        sb.append("; contentDescription: ");
        sb.append(m3478r());
        sb.append("; viewId: ");
        sb.append(m3490y());
        sb.append("; checkable: ");
        sb.append(m3425C());
        sb.append("; checked: ");
        sb.append(m3427D());
        sb.append("; focusable: ");
        sb.append(m3433G());
        sb.append("; focused: ");
        sb.append(m3435H());
        sb.append("; selected: ");
        sb.append(m3440L());
        sb.append("; clickable: ");
        sb.append(m3429E());
        sb.append("; longClickable: ");
        sb.append(m3437I());
        sb.append("; enabled: ");
        sb.append(m3431F());
        sb.append("; password: ");
        sb.append(m3438J());
        sb.append("; scrollable: " + m3439K());
        sb.append("; [");
        List<a> m3463i = m3463i();
        for (int i6 = 0; i6 < m3463i.size(); i6++) {
            a aVar = m3463i.get(i6);
            String m3416j = m3416j(aVar.m3494b());
            if (m3416j.equals("ACTION_UNKNOWN") && aVar.m3495c() != null) {
                m3416j = aVar.m3495c().toString();
            }
            sb.append(m3416j);
            if (i6 != m3463i.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* renamed from: u0 */
    public void m3484u0(View view, int i6) {
        this.f3348b = i6;
        this.f3347a.setParent(view, i6);
    }

    /* renamed from: v */
    public CharSequence m3485v() {
        return this.f3347a.getPackageName();
    }

    /* renamed from: v0 */
    public void m3486v0(d dVar) {
        this.f3347a.setRangeInfo((AccessibilityNodeInfo.RangeInfo) dVar.f3395a);
    }

    /* renamed from: w0 */
    public void m3487w0(CharSequence charSequence) {
        this.f3347a.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", charSequence);
    }

    /* renamed from: x */
    public CharSequence m3488x() {
        if (!m3421z()) {
            return this.f3347a.getText();
        }
        List<Integer> m3415h = m3415h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        List<Integer> m3415h2 = m3415h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        List<Integer> m3415h3 = m3415h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        List<Integer> m3415h4 = m3415h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        SpannableString spannableString = new SpannableString(TextUtils.substring(this.f3347a.getText(), 0, this.f3347a.getText().length()));
        for (int i6 = 0; i6 < m3415h.size(); i6++) {
            spannableString.setSpan(new C0629a(m3415h4.get(i6).intValue(), this, m3480s().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), m3415h.get(i6).intValue(), m3415h2.get(i6).intValue(), m3415h3.get(i6).intValue());
        }
        return spannableString;
    }

    /* renamed from: x0 */
    public void m3489x0(boolean z5) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f3347a.setScreenReaderFocusable(z5);
        } else {
            m3412W(1, z5);
        }
    }

    /* renamed from: y */
    public String m3490y() {
        return this.f3347a.getViewIdResourceName();
    }

    /* renamed from: y0 */
    public void m3491y0(boolean z5) {
        this.f3347a.setScrollable(z5);
    }

    /* renamed from: z0 */
    public void m3492z0(boolean z5) {
        this.f3347a.setSelected(z5);
    }
}
