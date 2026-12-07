package androidx.core.os;

import android.os.LocaleList;
import androidx.annotation.x0;
import java.util.Locale;

/* JADX INFO: compiled from: LocaleListPlatformWrapper.java */
/* JADX INFO: loaded from: classes2.dex */
@x0(24)
final class s implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LocaleList f43270a;

    s(Object obj) {
        this.f43270a = (LocaleList) obj;
    }

    @Override // androidx.core.os.r
    public String a() {
        return this.f43270a.toLanguageTags();
    }

    @Override // androidx.core.os.r
    public Locale b(String[] strArr) {
        return this.f43270a.getFirstMatch(strArr);
    }

    @Override // androidx.core.os.r
    public int c(Locale locale) {
        return this.f43270a.indexOf(locale);
    }

    @Override // androidx.core.os.r
    public Object e() {
        return this.f43270a;
    }

    public boolean equals(Object obj) {
        return this.f43270a.equals(((r) obj).e());
    }

    @Override // androidx.core.os.r
    public Locale get(int i10) {
        return this.f43270a.get(i10);
    }

    public int hashCode() {
        return this.f43270a.hashCode();
    }

    @Override // androidx.core.os.r
    public boolean isEmpty() {
        return this.f43270a.isEmpty();
    }

    @Override // androidx.core.os.r
    public int size() {
        return this.f43270a.size();
    }

    public String toString() {
        return this.f43270a.toString();
    }
}