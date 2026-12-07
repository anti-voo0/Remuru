package oa;

import dagger.internal.h;
import dagger.internal.t;
import dagger.internal.w;
import dagger.internal.x;

/* JADX INFO: compiled from: AccessibilityEventFilterProvider_Factory.java */
/* JADX INFO: loaded from: classes6.dex */
@dagger.internal.e
@x("javax.inject.Singleton")
@w
public final class d implements h<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t<f> f114548a;

    private d(t<f> characterAIAccessibilityEventFilterProvider) {
        this.f114548a = characterAIAccessibilityEventFilterProvider;
    }

    public static d a(t<f> characterAIAccessibilityEventFilterProvider) {
        return new d(characterAIAccessibilityEventFilterProvider);
    }

    public static c c(f characterAIAccessibilityEventFilter) {
        return new c(characterAIAccessibilityEventFilter);
    }

    @Override // wb.c, sb.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return new c(this.f114548a.get());
    }
}