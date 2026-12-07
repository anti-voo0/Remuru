package com.google.common.base;

import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: JdkPattern.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@k
final class z extends h implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f82034b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Pattern f82035a;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: JdkPattern.java */
    static final class a extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Matcher f82036a;

        a(Matcher matcher) {
            matcher.getClass();
            this.f82036a = matcher;
        }

        @Override // com.google.common.base.g
        public int a() {
            return this.f82036a.end();
        }

        @Override // com.google.common.base.g
        public boolean b() {
            return this.f82036a.find();
        }

        @Override // com.google.common.base.g
        public boolean c(int index) {
            return this.f82036a.find(index);
        }

        @Override // com.google.common.base.g
        public boolean d() {
            return this.f82036a.matches();
        }

        @Override // com.google.common.base.g
        public String e(String replacement) {
            return this.f82036a.replaceAll(replacement);
        }

        @Override // com.google.common.base.g
        public int f() {
            return this.f82036a.start();
        }
    }

    z(Pattern pattern) {
        pattern.getClass();
        this.f82035a = pattern;
    }

    @Override // com.google.common.base.h
    public int b() {
        return this.f82035a.flags();
    }

    @Override // com.google.common.base.h
    public g d(CharSequence t10) {
        return new a(this.f82035a.matcher(t10));
    }

    @Override // com.google.common.base.h
    public String e() {
        return this.f82035a.pattern();
    }

    @Override // com.google.common.base.h
    public String toString() {
        return this.f82035a.toString();
    }
}