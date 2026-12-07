.class public final Lorg/tensorflow/lite/e;
.super Lorg/tensorflow/lite/i;
.source "Interpreter.java"

# interfaces
.implements Lorg/tensorflow/lite/f;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/tensorflow/lite/e$a;
    }
.end annotation


# instance fields
.field private final c:Lorg/tensorflow/lite/NativeInterpreterWrapperExperimental;


# direct methods
.method public constructor <init>(Ljava/io/File;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "modelFile"
        }
    .end annotation

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lorg/tensorflow/lite/e;-><init>(Ljava/io/File;Lorg/tensorflow/lite/e$a;)V

    return-void
.end method

.method public constructor <init>(Ljava/io/File;Lorg/tensorflow/lite/e$a;)V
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
    .line 2
    new-instance v0, Lorg/tensorflow/lite/NativeInterpreterWrapperExperimental;

    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p1

    .line 3
    invoke-direct {v0, p1, p2}, Lorg/tensorflow/lite/NativeInterpreterWrapper;-><init>(Ljava/lang/String;Lorg/tensorflow/lite/i$a;)V

    .line 4
    invoke-direct {p0, v0}, Lorg/tensorflow/lite/e;-><init>(Lorg/tensorflow/lite/NativeInterpreterWrapperExperimental;)V

    return-void
.end method

.method public constructor <init>(Ljava/nio/ByteBuffer;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "byteBuffer"
        }
    .end annotation

    .prologue
    const/4 v0, 0x0

    .line 5
    invoke-direct {p0, p1, v0}, Lorg/tensorflow/lite/e;-><init>(Ljava/nio/ByteBuffer;Lorg/tensorflow/lite/e$a;)V

    return-void
.end method

.method public constructor <init>(Ljava/nio/ByteBuffer;Lorg/tensorflow/lite/e$a;)V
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
    .line 6
    new-instance v0, Lorg/tensorflow/lite/NativeInterpreterWrapperExperimental;

    .line 7
    invoke-direct {v0, p1, p2}, Lorg/tensorflow/lite/NativeInterpreterWrapper;-><init>(Ljava/nio/ByteBuffer;Lorg/tensorflow/lite/i$a;)V

    .line 8
    invoke-direct {p0, v0}, Lorg/tensorflow/lite/e;-><init>(Lorg/tensorflow/lite/NativeInterpreterWrapperExperimental;)V

    return-void
.end method

.method private constructor <init>(Lorg/tensorflow/lite/NativeInterpreterWrapperExperimental;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "wrapper"
        }
    .end annotation

    .prologue
    .line 9
    invoke-direct {p0, p1}, Lorg/tensorflow/lite/i;-><init>(Lorg/tensorflow/lite/NativeInterpreterWrapper;)V

    .line 10
    iput-object p1, p0, Lorg/tensorflow/lite/e;->c:Lorg/tensorflow/lite/NativeInterpreterWrapperExperimental;

    return-void
.end method


# virtual methods
.method public bridge synthetic C0(Ljava/lang/String;)I
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            "opName"
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Lorg/tensorflow/lite/i;->C0(Ljava/lang/String;)I

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public bridge synthetic D1()[Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Lorg/tensorflow/lite/i;->D1()[Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic G4(Ljava/lang/String;Ljava/lang/String;)Lorg/tensorflow/lite/l;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            "outputName",
            "signatureKey"
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Lorg/tensorflow/lite/i;->G4(Ljava/lang/String;Ljava/lang/String;)Lorg/tensorflow/lite/l;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic L4(I)Lorg/tensorflow/lite/l;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            "outputIndex"
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Lorg/tensorflow/lite/i;->L4(I)Lorg/tensorflow/lite/l;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic X3(Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000,
            0x1000
        }
        names = {
            "inputs",
            "outputs",
            "signatureKey"
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1, p2, p3}, Lorg/tensorflow/lite/i;->X3(Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;)V

    .line 4
    return-void
.end method

.method public bridge synthetic a4(Ljava/lang/String;)I
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            "opName"
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Lorg/tensorflow/lite/i;->a4(Ljava/lang/String;)I

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public bridge synthetic b2()I
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Lorg/tensorflow/lite/i;->b2()I

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public c()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/tensorflow/lite/i;->a()V

    .line 4
    iget-object v0, p0, Lorg/tensorflow/lite/e;->c:Lorg/tensorflow/lite/NativeInterpreterWrapperExperimental;

    .line 6
    invoke-virtual {v0}, Lorg/tensorflow/lite/NativeInterpreterWrapperExperimental;->u()V

    .line 9
    return-void
.end method

.method public bridge synthetic close()V
    .locals 0

    .prologue
    .line 1
    invoke-super {p0}, Lorg/tensorflow/lite/i;->close()V

    .line 4
    return-void
.end method

.method public d(Z)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "cancelled"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lorg/tensorflow/lite/i;->a:Lorg/tensorflow/lite/NativeInterpreterWrapper;

    .line 3
    invoke-virtual {v0, p1}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->t(Z)V

    .line 6
    return-void
.end method

.method public bridge synthetic d4(I[IZ)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000,
            0x1000
        }
        names = {
            "idx",
            "dims",
            "strict"
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1, p2, p3}, Lorg/tensorflow/lite/i;->d4(I[IZ)V

    .line 4
    return-void
.end method

.method public bridge synthetic e2(Ljava/lang/String;Ljava/lang/String;)Lorg/tensorflow/lite/l;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            "inputName",
            "signatureKey"
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Lorg/tensorflow/lite/i;->e2(Ljava/lang/String;Ljava/lang/String;)Lorg/tensorflow/lite/l;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic e3(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            "input",
            "output"
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Lorg/tensorflow/lite/i;->e3(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 4
    return-void
.end method

.method public bridge synthetic f1([Ljava/lang/Object;Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            "inputs",
            "outputs"
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Lorg/tensorflow/lite/i;->f1([Ljava/lang/Object;Ljava/util/Map;)V

    .line 4
    return-void
.end method

.method public bridge synthetic h2()V
    .locals 0

    .prologue
    .line 1
    invoke-super {p0}, Lorg/tensorflow/lite/i;->h2()V

    .line 4
    return-void
.end method

.method public bridge synthetic i4(Ljava/lang/String;)[Ljava/lang/String;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            "signatureKey"
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Lorg/tensorflow/lite/i;->i4(Ljava/lang/String;)[Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic k4()I
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Lorg/tensorflow/lite/i;->k4()I

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public bridge synthetic q2(Ljava/lang/String;)[Ljava/lang/String;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            "signatureKey"
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Lorg/tensorflow/lite/i;->q2(Ljava/lang/String;)[Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic t3(Ljava/util/Map;Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            "inputs",
            "outputs"
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Lorg/tensorflow/lite/i;->t3(Ljava/util/Map;Ljava/util/Map;)V

    .line 4
    return-void
.end method

.method public bridge synthetic u3()Ljava/lang/Long;
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Lorg/tensorflow/lite/i;->u3()Ljava/lang/Long;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic v4(I[I)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            "idx",
            "dims"
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Lorg/tensorflow/lite/i;->v4(I[I)V

    .line 4
    return-void
.end method

.method public bridge synthetic x1(I)Lorg/tensorflow/lite/l;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            "inputIndex"
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Lorg/tensorflow/lite/i;->x1(I)Lorg/tensorflow/lite/l;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
