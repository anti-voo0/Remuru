.class public interface abstract Lorg/tensorflow/lite/f;
.super Ljava/lang/Object;
.source "InterpreterApi.java"

# interfaces
.implements Ljava/lang/AutoCloseable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/tensorflow/lite/f$a;
    }
.end annotation


# direct methods
.method public static O(Ljava/nio/ByteBuffer;Lorg/tensorflow/lite/f$a;)Lorg/tensorflow/lite/f;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "byteBuffer",
            "options"
        }
    .end annotation

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    const/4 v0, 0x0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    invoke-virtual {p1}, Lorg/tensorflow/lite/f$a;->g()Lorg/tensorflow/lite/f$a$a;

    .line 8
    move-result-object v0

    .line 9
    :goto_0
    invoke-static {v0}, Lorg/tensorflow/lite/TensorFlowLite;->b(Lorg/tensorflow/lite/f$a$a;)Lorg/tensorflow/lite/h;

    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0, p0, p1}, Lorg/tensorflow/lite/h;->O(Ljava/nio/ByteBuffer;Lorg/tensorflow/lite/f$a;)Lorg/tensorflow/lite/f;

    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public static Y(Ljava/io/File;Lorg/tensorflow/lite/f$a;)Lorg/tensorflow/lite/f;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "modelFile",
            "options"
        }
    .end annotation

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    const/4 v0, 0x0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    invoke-virtual {p1}, Lorg/tensorflow/lite/f$a;->g()Lorg/tensorflow/lite/f$a$a;

    .line 8
    move-result-object v0

    .line 9
    :goto_0
    invoke-static {v0}, Lorg/tensorflow/lite/TensorFlowLite;->b(Lorg/tensorflow/lite/f$a$a;)Lorg/tensorflow/lite/h;

    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0, p0, p1}, Lorg/tensorflow/lite/h;->Y(Ljava/io/File;Lorg/tensorflow/lite/f$a;)Lorg/tensorflow/lite/f;

    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method


# virtual methods
.method public abstract C0(Ljava/lang/String;)I
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "opName"
        }
    .end annotation
.end method

.method public abstract D1()[Ljava/lang/String;
.end method

.method public abstract G4(Ljava/lang/String;Ljava/lang/String;)Lorg/tensorflow/lite/l;
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "outputName",
            "signatureKey"
        }
    .end annotation
.end method

.method public abstract L4(I)Lorg/tensorflow/lite/l;
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "outputIndex"
        }
    .end annotation
.end method

.method public abstract X3(Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;)V
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "inputs",
            "outputs",
            "signatureKey"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation
.end method

.method public abstract a4(Ljava/lang/String;)I
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "opName"
        }
    .end annotation
.end method

.method public abstract b2()I
.end method

.method public abstract close()V
.end method

.method public abstract d4(I[IZ)V
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "idx",
            "dims",
            "strict"
        }
    .end annotation
.end method

.method public abstract e2(Ljava/lang/String;Ljava/lang/String;)Lorg/tensorflow/lite/l;
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "inputName",
            "signatureKey"
        }
    .end annotation
.end method

.method public abstract e3(Ljava/lang/Object;Ljava/lang/Object;)V
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "input",
            "output"
        }
    .end annotation
.end method

.method public abstract f1([Ljava/lang/Object;Ljava/util/Map;)V
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "inputs",
            "outputs"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/Object;",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract h2()V
.end method

.method public abstract i4(Ljava/lang/String;)[Ljava/lang/String;
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "signatureKey"
        }
    .end annotation
.end method

.method public abstract k4()I
.end method

.method public abstract q2(Ljava/lang/String;)[Ljava/lang/String;
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "signatureKey"
        }
    .end annotation
.end method

.method public abstract t3(Ljava/util/Map;Ljava/util/Map;)V
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "inputs",
            "outputs"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract u3()Ljava/lang/Long;
.end method

.method public abstract v4(I[I)V
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "idx",
            "dims"
        }
    .end annotation
.end method

.method public abstract x1(I)Lorg/tensorflow/lite/l;
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "inputIndex"
        }
    .end annotation
.end method
