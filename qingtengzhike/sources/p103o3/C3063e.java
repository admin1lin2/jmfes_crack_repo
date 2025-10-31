package p103o3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.jmfes.digitalpen.R;
import p144v0.C3426a;

/* renamed from: o3.e */
/* loaded from: classes.dex */
public final class C3063e {

    /* renamed from: a */
    private final ConstraintLayout f13218a;

    /* renamed from: b */
    public final TextView f13219b;

    /* renamed from: c */
    public final Button f13220c;

    /* renamed from: d */
    public final Button f13221d;

    /* renamed from: e */
    public final Button f13222e;

    /* renamed from: f */
    public final Button f13223f;

    /* renamed from: g */
    public final TextView f13224g;

    /* renamed from: h */
    public final ImageView f13225h;

    /* renamed from: i */
    public final LinearLayout f13226i;

    /* renamed from: j */
    public final TextView f13227j;

    /* renamed from: k */
    public final TextView f13228k;

    /* renamed from: l */
    public final WebView f13229l;

    /* renamed from: m */
    public final TextView f13230m;

    private C3063e(ConstraintLayout constraintLayout, TextView textView, Button button, Button button2, Button button3, Button button4, TextView textView2, ImageView imageView, LinearLayout linearLayout, TextView textView3, TextView textView4, WebView webView, TextView textView5) {
        this.f13218a = constraintLayout;
        this.f13219b = textView;
        this.f13220c = button;
        this.f13221d = button2;
        this.f13222e = button3;
        this.f13223f = button4;
        this.f13224g = textView2;
        this.f13225h = imageView;
        this.f13226i = linearLayout;
        this.f13227j = textView3;
        this.f13228k = textView4;
        this.f13229l = webView;
        this.f13230m = textView5;
    }

    /* renamed from: a */
    public static C3063e m15319a(View view) {
        int i6 = R.id.account;
        TextView textView = (TextView) C3426a.m16978a(view, R.id.account);
        if (textView != null) {
            i6 = R.id.btn_logout;
            Button button = (Button) C3426a.m16978a(view, R.id.btn_logout);
            if (button != null) {
                i6 = R.id.btn_setting;
                Button button2 = (Button) C3426a.m16978a(view, R.id.btn_setting);
                if (button2 != null) {
                    i6 = R.id.btn_update;
                    Button button3 = (Button) C3426a.m16978a(view, R.id.btn_update);
                    if (button3 != null) {
                        i6 = R.id.btn_wallpaper;
                        Button button4 = (Button) C3426a.m16978a(view, R.id.btn_wallpaper);
                        if (button4 != null) {
                            i6 = R.id.classname;
                            TextView textView2 = (TextView) C3426a.m16978a(view, R.id.classname);
                            if (textView2 != null) {
                                i6 = R.id.imageView;
                                ImageView imageView = (ImageView) C3426a.m16978a(view, R.id.imageView);
                                if (imageView != null) {
                                    i6 = R.id.linearLayout;
                                    LinearLayout linearLayout = (LinearLayout) C3426a.m16978a(view, R.id.linearLayout);
                                    if (linearLayout != null) {
                                        i6 = R.id.mac;
                                        TextView textView3 = (TextView) C3426a.m16978a(view, R.id.mac);
                                        if (textView3 != null) {
                                            i6 = R.id.nickname;
                                            TextView textView4 = (TextView) C3426a.m16978a(view, R.id.nickname);
                                            if (textView4 != null) {
                                                i6 = R.id.report_view;
                                                WebView webView = (WebView) C3426a.m16978a(view, R.id.report_view);
                                                if (webView != null) {
                                                    i6 = R.id.text_notifications;
                                                    TextView textView5 = (TextView) C3426a.m16978a(view, R.id.text_notifications);
                                                    if (textView5 != null) {
                                                        return new C3063e((ConstraintLayout) view, textView, button, button2, button3, button4, textView2, imageView, linearLayout, textView3, textView4, webView, textView5);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i6)));
    }

    /* renamed from: c */
    public static C3063e m15320c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.fragment_notifications, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return m15319a(inflate);
    }

    /* renamed from: b */
    public ConstraintLayout m15321b() {
        return this.f13218a;
    }
}
