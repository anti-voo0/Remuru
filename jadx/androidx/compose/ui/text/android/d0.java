package androidx.compose.ui.text.android;

import java.text.CharacterIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.CharCompanionObject;

/* JADX INFO: compiled from: CharSequenceCharacterIterator.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\nH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\fJ\u000f\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\fJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u0016\u0010!\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001e¨\u0006\""}, d2 = {"Landroidx/compose/ui/text/android/d0;", "Ljava/lang/Object;", "Ljava/text/CharacterIterator;", "", "charSequence", "", "start", "end", "<init>", "(Ljava/lang/CharSequence;II)V", "", "first", "()C", "last", "current", "next", "previous", "position", "setIndex", "(I)C", "getBeginIndex", "()I", "getEndIndex", "getIndex", "", "clone", "()Ljava/lang/Object;", "a", "Ljava/lang/CharSequence;", "b", "I", "c", "d", "index", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class d0 implements CharacterIterator {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f36148e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final CharSequence f36149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f36150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f36151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f36152d;

    public d0(@qd.l CharSequence charSequence, int i10, int i11) {
        this.f36149a = charSequence;
        this.f36150b = i10;
        this.f36151c = i11;
        this.f36152d = i10;
    }

    @Override // java.text.CharacterIterator
    @qd.l
    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.text.CharacterIterator
    public char current() {
        int i10 = this.f36152d;
        return i10 == this.f36151c ? CharCompanionObject.f108275c : this.f36149a.charAt(i10);
    }

    @Override // java.text.CharacterIterator
    public char first() {
        this.f36152d = this.f36150b;
        return current();
    }

    @Override // java.text.CharacterIterator
    public int getBeginIndex() {
        return this.f36150b;
    }

    @Override // java.text.CharacterIterator
    public int getEndIndex() {
        return this.f36151c;
    }

    @Override // java.text.CharacterIterator
    public int getIndex() {
        return this.f36152d;
    }

    @Override // java.text.CharacterIterator
    public char last() {
        int i10 = this.f36150b;
        int i11 = this.f36151c;
        if (i10 == i11) {
            this.f36152d = i11;
            return CharCompanionObject.f108275c;
        }
        int i12 = i11 - 1;
        this.f36152d = i12;
        return this.f36149a.charAt(i12);
    }

    @Override // java.text.CharacterIterator
    public char next() {
        int i10 = this.f36152d + 1;
        this.f36152d = i10;
        int i11 = this.f36151c;
        if (i10 < i11) {
            return this.f36149a.charAt(i10);
        }
        this.f36152d = i11;
        return CharCompanionObject.f108275c;
    }

    @Override // java.text.CharacterIterator
    public char previous() {
        int i10 = this.f36152d;
        if (i10 <= this.f36150b) {
            return CharCompanionObject.f108275c;
        }
        int i11 = i10 - 1;
        this.f36152d = i11;
        return this.f36149a.charAt(i11);
    }

    @Override // java.text.CharacterIterator
    public char setIndex(int i10) {
        int i11 = this.f36150b;
        if (i10 > this.f36151c || i11 > i10) {
            throw new IllegalArgumentException("invalid position");
        }
        this.f36152d = i10;
        return current();
    }
}