package org.apache.commons.io;

import com.loc.o0;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class FileExistsException extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f116008a = 1;

    public FileExistsException() {
    }

    public FileExistsException(String str) {
        super(str);
    }

    public FileExistsException(File file) {
        super(o0.a("File ", file, " exists"));
    }
}