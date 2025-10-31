package androidx.appcompat.widget;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import androidx.core.util.C0622h;

/* renamed from: androidx.appcompat.widget.n0 */
/* loaded from: classes.dex */
final class C0314n0 {

    /* renamed from: a */
    private TextView f1463a;

    /* renamed from: b */
    private TextClassifier f1464b;

    /* renamed from: androidx.appcompat.widget.n0$a */
    private static final class a {
        /* renamed from: a */
        static TextClassifier m1356a(TextView textView) {
            Object systemService;
            TextClassifier textClassifier;
            TextClassifier textClassifier2;
            systemService = textView.getContext().getSystemService((Class<Object>) TextClassificationManager.class);
            TextClassificationManager textClassificationManager = (TextClassificationManager) systemService;
            if (textClassificationManager != null) {
                textClassifier2 = textClassificationManager.getTextClassifier();
                return textClassifier2;
            }
            textClassifier = TextClassifier.NO_OP;
            return textClassifier;
        }
    }

    C0314n0(TextView textView) {
        this.f1463a = (TextView) C0622h.m3361f(textView);
    }

    /* renamed from: a */
    public TextClassifier m1354a() {
        TextClassifier textClassifier = this.f1464b;
        return textClassifier == null ? a.m1356a(this.f1463a) : textClassifier;
    }

    /* renamed from: b */
    public void m1355b(TextClassifier textClassifier) {
        this.f1464b = textClassifier;
    }
}
