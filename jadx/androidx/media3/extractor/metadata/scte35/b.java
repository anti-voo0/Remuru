package androidx.media3.extractor.metadata.scte35;

import androidx.media3.common.g1;
import androidx.media3.common.util.h1;

/* JADX INFO: compiled from: SpliceCommand.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public abstract class b implements g1.a {
    public String toString() {
        return "SCTE-35 splice command: type=".concat(getClass().getSimpleName());
    }
}