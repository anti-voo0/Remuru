package io.reactivex.exceptions;

import io.reactivex.internal.util.k;
import pb.f;

/* JADX INFO: compiled from: Exceptions.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private a() {
        throw new IllegalStateException("No instances!");
    }

    @f
    public static RuntimeException a(@f Throwable th) {
        throw k.f(th);
    }

    public static void b(@f Throwable th) {
        if (th instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th);
        }
        if (th instanceof ThreadDeath) {
            throw ((ThreadDeath) th);
        }
        if (th instanceof LinkageError) {
            throw ((LinkageError) th);
        }
    }
}