package com.google.thirdparty.publicsuffix;

import com.google.common.annotations.e;
import com.google.common.base.a0;
import com.google.common.collect.m6;
import java.util.ArrayDeque;
import java.util.Deque;

/* JADX INFO: compiled from: TrieParser.java */
/* JADX INFO: loaded from: classes5.dex */
@com.google.common.annotations.b
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a0 f90439a = a0.p("");

    c() {
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private static int a(Deque<CharSequence> stack, CharSequence encoded, int start, m6.b<String, b> builder) {
        int length = encoded.length();
        char cCharAt = 0;
        int i10 = start;
        while (i10 < length && (cCharAt = encoded.charAt(i10)) != '&' && cCharAt != '?' && cCharAt != '!' && cCharAt != ':' && cCharAt != ',') {
            i10++;
        }
        stack.push(d(encoded.subSequence(start, i10)));
        if (cCharAt == '!' || cCharAt == '?' || cCharAt == ':' || cCharAt == ',') {
            a0 a0Var = f90439a;
            a0Var.getClass();
            String strM = a0Var.m(stack.iterator());
            if (strM.length() > 0) {
                builder.i(strM, b.b(cCharAt));
            }
        }
        int iA = i10 + 1;
        if (cCharAt != '?' && cCharAt != ',') {
            while (iA < length) {
                iA += a(stack, encoded, iA, builder);
                if (encoded.charAt(iA) == '?' || encoded.charAt(iA) == ',') {
                    iA++;
                    break;
                }
            }
        }
        stack.pop();
        return iA - start;
    }

    @e
    static m6<String, b> b(String encoded) {
        m6.b bVar = new m6.b();
        int length = encoded.length();
        int iA = 0;
        while (iA < length) {
            iA += a(new ArrayDeque(), encoded, iA, bVar);
        }
        return bVar.d();
    }

    static m6<String, b> c(CharSequence... encodedChunks) {
        return b(f90439a.n(encodedChunks));
    }

    private static CharSequence d(CharSequence s10) {
        return new StringBuilder(s10).reverse();
    }
}