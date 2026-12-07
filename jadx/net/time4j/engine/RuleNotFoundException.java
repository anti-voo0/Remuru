package net.time4j.engine;

/* JADX INFO: loaded from: classes7.dex */
public class RuleNotFoundException extends ChronoException {
    private static final long serialVersionUID = -5638437652574160520L;

    RuleNotFoundException(x<?> xVar, q<?> qVar) {
        super(b(xVar, qVar));
    }

    private static String a(x<?> xVar, Object obj) {
        return "Cannot find any rule for chronological unit \"" + c(obj) + "\" in: " + xVar.D().getName();
    }

    private static String b(x<?> xVar, q<?> qVar) {
        return "Cannot find any rule for chronological element \"" + qVar.name() + "\" in: " + xVar.D().getName();
    }

    private static String c(Object obj) {
        return obj instanceof Enum ? ((Enum) Enum.class.cast(obj)).name() : obj.toString();
    }

    RuleNotFoundException(String str) {
        super(str);
    }

    RuleNotFoundException(x<?> xVar, Object obj) {
        super(a(xVar, obj));
    }
}