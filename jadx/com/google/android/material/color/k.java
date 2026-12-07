package com.google.android.material.color;

import android.content.Context;
import android.content.res.loader.ResourcesLoader;
import android.os.ParcelFileDescriptor;
import android.system.Os;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.util.Map;

/* JADX INFO: compiled from: ColorResourcesLoaderCreator.java */
/* JADX INFO: loaded from: classes4.dex */
@x0(30)
final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f78658a = "ColorResLoaderCreator";

    private k() {
    }

    @q0
    static ResourcesLoader a(@o0 Context context, @o0 Map<Integer, Integer> map) throws Throwable {
        FileDescriptor fileDescriptorA;
        try {
            byte[] bArrJ = m.j(context, map);
            int length = bArrJ.length;
            if (bArrJ.length == 0) {
                return null;
            }
            try {
                fileDescriptorA = f.a("temp.arsc", 0);
                if (fileDescriptorA == null) {
                    if (fileDescriptorA != null) {
                        Os.close(fileDescriptorA);
                    }
                    return null;
                }
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(fileDescriptorA);
                    try {
                        fileOutputStream.write(bArrJ);
                        ParcelFileDescriptor parcelFileDescriptorDup = ParcelFileDescriptor.dup(fileDescriptorA);
                        try {
                            j.a();
                            ResourcesLoader resourcesLoaderA = i.a();
                            h.a(resourcesLoaderA, g.a(parcelFileDescriptorDup, null));
                            if (parcelFileDescriptorDup != null) {
                                parcelFileDescriptorDup.close();
                            }
                            fileOutputStream.close();
                            Os.close(fileDescriptorA);
                            return resourcesLoaderA;
                        } finally {
                        }
                    } finally {
                    }
                } catch (Throwable th) {
                    th = th;
                    if (fileDescriptorA != null) {
                        Os.close(fileDescriptorA);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                fileDescriptorA = null;
            }
        } catch (Exception unused) {
            return null;
        }
    }
}