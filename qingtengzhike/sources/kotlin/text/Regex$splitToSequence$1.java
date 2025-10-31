package kotlin.text;

import kotlin.coroutines.InterfaceC2681c;
import kotlin.coroutines.jvm.internal.InterfaceC2693d;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.sequences.AbstractC2722i;
import p041f4.C2449h;
import p097n4.InterfaceC3035p;

@InterfaceC2693d(m14178c = "kotlin.text.Regex$splitToSequence$1", m14179f = "Regex.kt", m14180l = {274, 282, 286}, m14181m = "invokeSuspend")
/* loaded from: classes.dex */
final class Regex$splitToSequence$1 extends RestrictedSuspendLambda implements InterfaceC3035p<AbstractC2722i<? super String>, InterfaceC2681c<? super C2449h>, Object> {
    final /* synthetic */ CharSequence $input;
    final /* synthetic */ int $limit;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ Regex this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Regex$splitToSequence$1(Regex regex, CharSequence charSequence, int i6, InterfaceC2681c<? super Regex$splitToSequence$1> interfaceC2681c) {
        super(2, interfaceC2681c);
        this.this$0 = regex;
        this.$input = charSequence;
        this.$limit = i6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC2681c<C2449h> create(Object obj, InterfaceC2681c<?> interfaceC2681c) {
        Regex$splitToSequence$1 regex$splitToSequence$1 = new Regex$splitToSequence$1(this.this$0, this.$input, this.$limit, interfaceC2681c);
        regex$splitToSequence$1.L$0 = obj;
        return regex$splitToSequence$1;
    }

    @Override // p097n4.InterfaceC3035p
    public final Object invoke(AbstractC2722i<? super String> abstractC2722i, InterfaceC2681c<? super C2449h> interfaceC2681c) {
        return ((Regex$splitToSequence$1) create(abstractC2722i, interfaceC2681c)).invokeSuspend(C2449h.f11828a);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0072 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009e A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0070 -> B:13:0x0073). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.C2688a.m14175d()
            int r1 = r10.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L33
            if (r1 == r4) goto L2e
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            p041f4.C2446e.m13275b(r11)
            goto L9f
        L16:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L1e:
            int r1 = r10.I$0
            java.lang.Object r5 = r10.L$1
            java.util.regex.Matcher r5 = (java.util.regex.Matcher) r5
            java.lang.Object r6 = r10.L$0
            kotlin.sequences.i r6 = (kotlin.sequences.AbstractC2722i) r6
            p041f4.C2446e.m13275b(r11)
            r7 = r10
            r11 = r5
            goto L73
        L2e:
            p041f4.C2446e.m13275b(r11)
            goto Lb1
        L33:
            p041f4.C2446e.m13275b(r11)
            java.lang.Object r11 = r10.L$0
            kotlin.sequences.i r11 = (kotlin.sequences.AbstractC2722i) r11
            kotlin.text.Regex r1 = r10.this$0
            java.util.regex.Pattern r1 = kotlin.text.Regex.access$getNativePattern$p(r1)
            java.lang.CharSequence r5 = r10.$input
            java.util.regex.Matcher r1 = r1.matcher(r5)
            int r5 = r10.$limit
            if (r5 == r4) goto La2
            boolean r5 = r1.find()
            if (r5 != 0) goto L51
            goto La2
        L51:
            r5 = 0
            r7 = r10
            r6 = r11
            r11 = r1
            r1 = 0
        L56:
            java.lang.CharSequence r8 = r7.$input
            int r9 = r11.start()
            java.lang.CharSequence r5 = r8.subSequence(r5, r9)
            java.lang.String r5 = r5.toString()
            r7.L$0 = r6
            r7.L$1 = r11
            r7.I$0 = r1
            r7.label = r3
            java.lang.Object r5 = r6.mo14277c(r5, r7)
            if (r5 != r0) goto L73
            return r0
        L73:
            int r5 = r11.end()
            int r1 = r1 + r4
            int r8 = r7.$limit
            int r8 = r8 - r4
            if (r1 == r8) goto L83
            boolean r8 = r11.find()
            if (r8 != 0) goto L56
        L83:
            java.lang.CharSequence r11 = r7.$input
            int r1 = r11.length()
            java.lang.CharSequence r11 = r11.subSequence(r5, r1)
            java.lang.String r11 = r11.toString()
            r1 = 0
            r7.L$0 = r1
            r7.L$1 = r1
            r7.label = r2
            java.lang.Object r11 = r6.mo14277c(r11, r7)
            if (r11 != r0) goto L9f
            return r0
        L9f:
            f4.h r11 = p041f4.C2449h.f11828a
            return r11
        La2:
            java.lang.CharSequence r1 = r10.$input
            java.lang.String r1 = r1.toString()
            r10.label = r4
            java.lang.Object r11 = r11.mo14277c(r1, r10)
            if (r11 != r0) goto Lb1
            return r0
        Lb1:
            f4.h r11 = p041f4.C2449h.f11828a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.text.Regex$splitToSequence$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
