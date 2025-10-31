package androidx.media;

import android.media.AudioAttributes;
import androidx.versionedparcelable.AbstractC1247a;

/* loaded from: classes.dex */
public final class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(AbstractC1247a abstractC1247a) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.f4403a = (AudioAttributes) abstractC1247a.m7137r(audioAttributesImplApi21.f4403a, 1);
        audioAttributesImplApi21.f4404b = abstractC1247a.m7135p(audioAttributesImplApi21.f4404b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, AbstractC1247a abstractC1247a) {
        abstractC1247a.m7143x(false, false);
        abstractC1247a.m7117H(audioAttributesImplApi21.f4403a, 1);
        abstractC1247a.m7115F(audioAttributesImplApi21.f4404b, 2);
    }
}
