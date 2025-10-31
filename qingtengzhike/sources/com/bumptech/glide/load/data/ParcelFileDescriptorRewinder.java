package com.bumptech.glide.load.data;

import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import com.bumptech.glide.load.data.InterfaceC1401e;
import java.io.IOException;

/* loaded from: classes.dex */
public final class ParcelFileDescriptorRewinder implements InterfaceC1401e<ParcelFileDescriptor> {

    /* renamed from: a */
    private final InternalRewinder f6273a;

    private static final class InternalRewinder {

        /* renamed from: a */
        private final ParcelFileDescriptor f6274a;

        InternalRewinder(ParcelFileDescriptor parcelFileDescriptor) {
            this.f6274a = parcelFileDescriptor;
        }

        ParcelFileDescriptor rewind() {
            try {
                Os.lseek(this.f6274a.getFileDescriptor(), 0L, OsConstants.SEEK_SET);
                return this.f6274a;
            } catch (ErrnoException e6) {
                throw new IOException(e6);
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.data.ParcelFileDescriptorRewinder$a */
    public static final class C1396a implements InterfaceC1401e.a<ParcelFileDescriptor> {
        @Override // com.bumptech.glide.load.data.InterfaceC1401e.a
        /* renamed from: a */
        public Class<ParcelFileDescriptor> mo7731a() {
            return ParcelFileDescriptor.class;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC1401e.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC1401e<ParcelFileDescriptor> mo7732b(ParcelFileDescriptor parcelFileDescriptor) {
            return new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }
    }

    public ParcelFileDescriptorRewinder(ParcelFileDescriptor parcelFileDescriptor) {
        this.f6273a = new InternalRewinder(parcelFileDescriptor);
    }

    /* renamed from: c */
    public static boolean m7727c() {
        return true;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC1401e
    /* renamed from: b */
    public void mo7729b() {
    }

    @Override // com.bumptech.glide.load.data.InterfaceC1401e
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public ParcelFileDescriptor mo7728a() {
        return this.f6273a.rewind();
    }
}
