package p149w;

import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
import androidx.core.util.C0617c;
import androidx.core.util.C0622h;
import androidx.core.view.C0664b1;
import androidx.core.view.C0668c;

@SuppressLint({"PrivateConstructorForUtilityClass"})
/* renamed from: w.f */
/* loaded from: classes.dex */
public final class C3445f {

    /* renamed from: w.f$a */
    class a extends InputConnectionWrapper {

        /* renamed from: a */
        final /* synthetic */ c f14388a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InputConnection inputConnection, boolean z5, c cVar) {
            super(inputConnection, z5);
            this.f14388a = cVar;
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean commitContent(InputContentInfo inputContentInfo, int i6, Bundle bundle) {
            if (this.f14388a.mo17030a(C3450k.m17041f(inputContentInfo), i6, bundle)) {
                return true;
            }
            return super.commitContent(inputContentInfo, i6, bundle);
        }
    }

    /* renamed from: w.f$b */
    class b extends InputConnectionWrapper {

        /* renamed from: a */
        final /* synthetic */ c f14389a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(InputConnection inputConnection, boolean z5, c cVar) {
            super(inputConnection, z5);
            this.f14389a = cVar;
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean performPrivateCommand(String str, Bundle bundle) {
            if (C3445f.m17035e(str, bundle, this.f14389a)) {
                return true;
            }
            return super.performPrivateCommand(str, bundle);
        }
    }

    /* renamed from: w.f$c */
    public interface c {
        /* renamed from: a */
        boolean mo17030a(C3450k c3450k, int i6, Bundle bundle);
    }

    /* renamed from: b */
    private static c m17032b(final View view) {
        C0622h.m3361f(view);
        return new c() { // from class: w.e
            @Override // p149w.C3445f.c
            /* renamed from: a */
            public final boolean mo17030a(C3450k c3450k, int i6, Bundle bundle) {
                boolean m17036f;
                m17036f = C3445f.m17036f(view, c3450k, i6, bundle);
                return m17036f;
            }
        };
    }

    /* renamed from: c */
    public static InputConnection m17033c(View view, InputConnection inputConnection, EditorInfo editorInfo) {
        return m17034d(inputConnection, editorInfo, m17032b(view));
    }

    @Deprecated
    /* renamed from: d */
    public static InputConnection m17034d(InputConnection inputConnection, EditorInfo editorInfo, c cVar) {
        C0617c.m3351c(inputConnection, "inputConnection must be non-null");
        C0617c.m3351c(editorInfo, "editorInfo must be non-null");
        C0617c.m3351c(cVar, "onCommitContentListener must be non-null");
        return Build.VERSION.SDK_INT >= 25 ? new a(inputConnection, false, cVar) : C3443d.m17021a(editorInfo).length == 0 ? inputConnection : new b(inputConnection, false, cVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* renamed from: e */
    static boolean m17035e(String str, Bundle bundle, c cVar) {
        boolean z5;
        ResultReceiver resultReceiver;
        ?? r02 = 0;
        r02 = 0;
        if (bundle == null) {
            return false;
        }
        if (TextUtils.equals("androidx.core.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT", str)) {
            z5 = false;
        } else {
            if (!TextUtils.equals("android.support.v13.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT", str)) {
                return false;
            }
            z5 = true;
        }
        try {
            resultReceiver = (ResultReceiver) bundle.getParcelable(z5 ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER");
        } catch (Throwable th) {
            th = th;
            resultReceiver = 0;
        }
        try {
            Uri uri = (Uri) bundle.getParcelable(z5 ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_URI" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_URI");
            ClipDescription clipDescription = (ClipDescription) bundle.getParcelable(z5 ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION");
            Uri uri2 = (Uri) bundle.getParcelable(z5 ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI");
            int i6 = bundle.getInt(z5 ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS");
            Bundle bundle2 = (Bundle) bundle.getParcelable(z5 ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_OPTS" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_OPTS");
            if (uri != null && clipDescription != null) {
                r02 = cVar.mo17030a(new C3450k(uri, clipDescription, uri2), i6, bundle2);
            }
            if (resultReceiver != 0) {
                resultReceiver.send(r02, null);
            }
            return r02;
        } catch (Throwable th2) {
            th = th2;
            if (resultReceiver != 0) {
                resultReceiver.send(0, null);
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static /* synthetic */ boolean m17036f(View view, C3450k c3450k, int i6, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 25 && (i6 & 1) != 0) {
            try {
                c3450k.m17045d();
                InputContentInfo inputContentInfo = (InputContentInfo) c3450k.m17046e();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", inputContentInfo);
            } catch (Exception e6) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e6);
                return false;
            }
        }
        return C0664b1.m3618k0(view, new C0668c.a(new ClipData(c3450k.m17043b(), new ClipData.Item(c3450k.m17042a())), 2).m3807d(c3450k.m17044c()).m3805b(bundle).m3804a()) == null;
    }
}
