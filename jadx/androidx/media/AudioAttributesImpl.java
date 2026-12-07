package androidx.media;

import android.os.Bundle;
import androidx.annotation.o0;

/* JADX INFO: loaded from: classes2.dex */
interface AudioAttributesImpl extends androidx.versionedparcelable.g {
    Object f();

    int g();

    int getContentType();

    int getFlags();

    int h();

    int i();

    int j();

    @o0
    Bundle toBundle();
}