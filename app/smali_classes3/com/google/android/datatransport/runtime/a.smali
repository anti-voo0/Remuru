.class public final synthetic Lcom/google/android/datatransport/runtime/a;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"


# direct methods
.method public static a(ILcom/google/firebase/encoders/c$b;)Lcom/google/firebase/encoders/c;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/firebase/encoders/proto/a;

    .line 3
    invoke-direct {v0}, Lcom/google/firebase/encoders/proto/a;-><init>()V

    .line 6
    invoke-virtual {v0, p0}, Lcom/google/firebase/encoders/proto/a;->d(I)Lcom/google/firebase/encoders/proto/a;

    .line 9
    invoke-virtual {v0}, Lcom/google/firebase/encoders/proto/a;->a()Lcom/google/firebase/encoders/proto/d;

    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p1, p0}, Lcom/google/firebase/encoders/c$b;->b(Ljava/lang/annotation/Annotation;)Lcom/google/firebase/encoders/c$b;

    .line 16
    invoke-virtual {p1}, Lcom/google/firebase/encoders/c$b;->a()Lcom/google/firebase/encoders/c;

    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method
