package com.bumptech.glide.load.data;

import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import androidx.annotation.o0;
import androidx.annotation.x0;
import com.bumptech.glide.load.data.e;
import java.io.IOException;

/* JADX INFO: compiled from: ParcelFileDescriptorRewinder.java */
/* JADX INFO: loaded from: classes3.dex */
public final class m implements e<ParcelFileDescriptor> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f75049a;

    /* JADX INFO: compiled from: ParcelFileDescriptorRewinder.java */
    @x0(21)
    public static final class a implements e.a<ParcelFileDescriptor> {
        @Override // com.bumptech.glide.load.data.e.a
        @o0
        public Class<ParcelFileDescriptor> a() {
            return ParcelFileDescriptor.class;
        }

        @Override // com.bumptech.glide.load.data.e.a
        @o0
        public e<ParcelFileDescriptor> b(@o0 ParcelFileDescriptor parcelFileDescriptor) {
            return new m(parcelFileDescriptor);
        }

        @o0
        public e<ParcelFileDescriptor> c(@o0 ParcelFileDescriptor parcelFileDescriptor) {
            return new m(parcelFileDescriptor);
        }
    }

    /* JADX INFO: compiled from: ParcelFileDescriptorRewinder.java */
    @x0(21)
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ParcelFileDescriptor f75050a;

        b(ParcelFileDescriptor parcelFileDescriptor) {
            this.f75050a = parcelFileDescriptor;
        }

        ParcelFileDescriptor a() throws IOException {
            try {
                Os.lseek(this.f75050a.getFileDescriptor(), 0L, OsConstants.SEEK_SET);
                return this.f75050a;
            } catch (ErrnoException e10) {
                throw new IOException(e10);
            }
        }
    }

    @x0(21)
    public m(ParcelFileDescriptor parcelFileDescriptor) {
        this.f75049a = new b(parcelFileDescriptor);
    }

    public static boolean c() {
        return true;
    }

    @Override // com.bumptech.glide.load.data.e
    @o0
    @x0(21)
    public ParcelFileDescriptor a() throws IOException {
        return this.f75049a.a();
    }

    @Override // com.bumptech.glide.load.data.e
    public void b() {
    }

    @o0
    @x0(21)
    public ParcelFileDescriptor d() throws IOException {
        return this.f75049a.a();
    }
}