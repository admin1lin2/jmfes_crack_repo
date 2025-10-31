package androidx.media;

import androidx.versionedparcelable.AbstractC1247a;

/* loaded from: classes.dex */
public final class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(AbstractC1247a abstractC1247a) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        audioAttributesCompat.f4402a = (AudioAttributesImpl) abstractC1247a.m7141v(audioAttributesCompat.f4402a, 1);
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, AbstractC1247a abstractC1247a) {
        abstractC1247a.m7143x(false, false);
        abstractC1247a.m7122M(audioAttributesCompat.f4402a, 1);
    }
}
