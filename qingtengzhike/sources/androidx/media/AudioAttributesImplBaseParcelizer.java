package androidx.media;

import androidx.versionedparcelable.AbstractC1247a;

/* loaded from: classes.dex */
public final class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(AbstractC1247a abstractC1247a) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f4405a = abstractC1247a.m7135p(audioAttributesImplBase.f4405a, 1);
        audioAttributesImplBase.f4406b = abstractC1247a.m7135p(audioAttributesImplBase.f4406b, 2);
        audioAttributesImplBase.f4407c = abstractC1247a.m7135p(audioAttributesImplBase.f4407c, 3);
        audioAttributesImplBase.f4408d = abstractC1247a.m7135p(audioAttributesImplBase.f4408d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, AbstractC1247a abstractC1247a) {
        abstractC1247a.m7143x(false, false);
        abstractC1247a.m7115F(audioAttributesImplBase.f4405a, 1);
        abstractC1247a.m7115F(audioAttributesImplBase.f4406b, 2);
        abstractC1247a.m7115F(audioAttributesImplBase.f4407c, 3);
        abstractC1247a.m7115F(audioAttributesImplBase.f4408d, 4);
    }
}
