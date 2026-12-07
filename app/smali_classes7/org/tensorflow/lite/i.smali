.class Lorg/tensorflow/lite/i;
.super Ljava/lang/Object;
.source "InterpreterImpl.java"

# interfaces
.implements Lorg/tensorflow/lite/f;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/tensorflow/lite/i$a;
    }
.end annotation


# instance fields
.field a:Lorg/tensorflow/lite/NativeInterpreterWrapper;

.field private final b:[Ljava/lang/String;


# direct methods
.method constructor <init>(Ljava/io/File;Lorg/tensorflow/lite/i$a;)V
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
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Lorg/tensorflow/lite/NativeInterpreterWrapper;

    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1, p2}, Lorg/tensorflow/lite/NativeInterpreterWrapper;-><init>(Ljava/lang/String;Lorg/tensorflow/lite/i$a;)V

    iput-object v0, p0, Lorg/tensorflow/lite/i;->a:Lorg/tensorflow/lite/NativeInterpreterWrapper;

    .line 3
    invoke-virtual {p0}, Lorg/tensorflow/lite/i;->D1()[Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lorg/tensorflow/lite/i;->b:[Ljava/lang/String;

    return-void
.end method

.method constructor <init>(Ljava/nio/ByteBuffer;Lorg/tensorflow/lite/i$a;)V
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
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    new-instance v0, Lorg/tensorflow/lite/NativeInterpreterWrapper;

    invoke-direct {v0, p1, p2}, Lorg/tensorflow/lite/NativeInterpreterWrapper;-><init>(Ljava/nio/ByteBuffer;Lorg/tensorflow/lite/i$a;)V

    iput-object v0, p0, Lorg/tensorflow/lite/i;->a:Lorg/tensorflow/lite/NativeInterpreterWrapper;

    .line 6
    invoke-virtual {p0}, Lorg/tensorflow/lite/i;->D1()[Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lorg/tensorflow/lite/i;->b:[Ljava/lang/String;

    return-void
.end method

.method constructor <init>(Lorg/tensorflow/lite/NativeInterpreterWrapper;)V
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
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    iput-object p1, p0, Lorg/tensorflow/lite/i;->a:Lorg/tensorflow/lite/NativeInterpreterWrapper;

    .line 9
    invoke-virtual {p0}, Lorg/tensorflow/lite/i;->D1()[Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lorg/tensorflow/lite/i;->b:[Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public C0(Ljava/lang/String;)I
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "opName"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/tensorflow/lite/i;->a()V

    .line 4
    iget-object v0, p0, Lorg/tensorflow/lite/i;->a:Lorg/tensorflow/lite/NativeInterpreterWrapper;

    .line 6
    invoke-virtual {v0, p1}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->C0(Ljava/lang/String;)I

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public D1()[Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/tensorflow/lite/i;->a()V

    .line 4
    iget-object v0, p0, Lorg/tensorflow/lite/i;->a:Lorg/tensorflow/lite/NativeInterpreterWrapper;

    .line 6
    invoke-virtual {v0}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->D1()[Ljava/lang/String;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public G4(Ljava/lang/String;Ljava/lang/String;)Lorg/tensorflow/lite/l;
    .locals 3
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

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/tensorflow/lite/i;->a()V

    .line 4
    if-nez p2, :cond_0

    .line 6
    iget-object v0, p0, Lorg/tensorflow/lite/i;->b:[Ljava/lang/String;

    .line 8
    array-length v1, v0

    .line 9
    const/4 v2, 0x1

    .line 10
    if-ne v1, v2, :cond_0

    .line 12
    const/4 p2, 0x0

    .line 13
    aget-object p2, v0, p2

    .line 15
    :cond_0
    if-eqz p2, :cond_1

    .line 17
    iget-object v0, p0, Lorg/tensorflow/lite/i;->a:Lorg/tensorflow/lite/NativeInterpreterWrapper;

    .line 19
    invoke-virtual {v0, p1, p2}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->h(Ljava/lang/String;Ljava/lang/String;)Lorg/tensorflow/lite/TensorImpl;

    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 24
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 26
    new-instance p2, Ljava/lang/StringBuilder;

    .line 28
    const-string v0, "Input error: SignatureDef signatureKey should not be null. null is only allowed if the model has a single Signature. Available Signatures: "

    .line 30
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 33
    iget-object v0, p0, Lorg/tensorflow/lite/i;->b:[Ljava/lang/String;

    .line 35
    invoke-static {v0}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    move-result-object p2

    .line 46
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 49
    throw p1
.end method

.method public L4(I)Lorg/tensorflow/lite/l;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "outputIndex"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/tensorflow/lite/i;->a()V

    .line 4
    iget-object v0, p0, Lorg/tensorflow/lite/i;->a:Lorg/tensorflow/lite/NativeInterpreterWrapper;

    .line 6
    invoke-virtual {v0, p1}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->g(I)Lorg/tensorflow/lite/TensorImpl;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public X3(Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;)V
    .locals 3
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

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/tensorflow/lite/i;->a()V

    .line 4
    if-nez p3, :cond_0

    .line 6
    iget-object v0, p0, Lorg/tensorflow/lite/i;->b:[Ljava/lang/String;

    .line 8
    array-length v1, v0

    .line 9
    const/4 v2, 0x1

    .line 10
    if-ne v1, v2, :cond_0

    .line 12
    const/4 p3, 0x0

    .line 13
    aget-object p3, v0, p3

    .line 15
    :cond_0
    if-eqz p3, :cond_1

    .line 17
    iget-object v0, p0, Lorg/tensorflow/lite/i;->a:Lorg/tensorflow/lite/NativeInterpreterWrapper;

    .line 19
    invoke-virtual {v0, p1, p2, p3}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->X3(Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;)V

    .line 22
    return-void

    .line 23
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 25
    new-instance p2, Ljava/lang/StringBuilder;

    .line 27
    const-string p3, "Input error: SignatureDef signatureKey should not be null. null is only allowed if the model has a single Signature. Available Signatures: "

    .line 29
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 32
    iget-object p3, p0, Lorg/tensorflow/lite/i;->b:[Ljava/lang/String;

    .line 34
    invoke-static {p3}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 37
    move-result-object p3

    .line 38
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    move-result-object p2

    .line 45
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 48
    throw p1
.end method

.method a()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lorg/tensorflow/lite/i;->a:Lorg/tensorflow/lite/NativeInterpreterWrapper;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 8
    const-string v1, "Internal error: The Interpreter has already been closed."

    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 13
    throw v0
.end method

.method public a4(Ljava/lang/String;)I
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "opName"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/tensorflow/lite/i;->a()V

    .line 4
    iget-object v0, p0, Lorg/tensorflow/lite/i;->a:Lorg/tensorflow/lite/NativeInterpreterWrapper;

    .line 6
    invoke-virtual {v0, p1}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->a4(Ljava/lang/String;)I

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method b()I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/tensorflow/lite/i;->a()V

    .line 4
    iget-object v0, p0, Lorg/tensorflow/lite/i;->a:Lorg/tensorflow/lite/NativeInterpreterWrapper;

    .line 6
    invoke-virtual {v0}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->d()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public b2()I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/tensorflow/lite/i;->a()V

    .line 4
    iget-object v0, p0, Lorg/tensorflow/lite/i;->a:Lorg/tensorflow/lite/NativeInterpreterWrapper;

    .line 6
    invoke-virtual {v0}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->b2()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public close()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/tensorflow/lite/i;->a:Lorg/tensorflow/lite/NativeInterpreterWrapper;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->close()V

    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lorg/tensorflow/lite/i;->a:Lorg/tensorflow/lite/NativeInterpreterWrapper;

    .line 11
    :cond_0
    return-void
.end method

.method public d4(I[IZ)V
    .locals 1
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

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/tensorflow/lite/i;->a()V

    .line 4
    iget-object v0, p0, Lorg/tensorflow/lite/i;->a:Lorg/tensorflow/lite/NativeInterpreterWrapper;

    .line 6
    invoke-virtual {v0, p1, p2, p3}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->d4(I[IZ)V

    .line 9
    return-void
.end method

.method public e2(Ljava/lang/String;Ljava/lang/String;)Lorg/tensorflow/lite/l;
    .locals 3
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

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/tensorflow/lite/i;->a()V

    .line 4
    if-nez p2, :cond_0

    .line 6
    iget-object v0, p0, Lorg/tensorflow/lite/i;->b:[Ljava/lang/String;

    .line 8
    array-length v1, v0

    .line 9
    const/4 v2, 0x1

    .line 10
    if-ne v1, v2, :cond_0

    .line 12
    const/4 p2, 0x0

    .line 13
    aget-object p2, v0, p2

    .line 15
    :cond_0
    if-eqz p2, :cond_1

    .line 17
    iget-object v0, p0, Lorg/tensorflow/lite/i;->a:Lorg/tensorflow/lite/NativeInterpreterWrapper;

    .line 19
    invoke-virtual {v0, p1, p2}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->f(Ljava/lang/String;Ljava/lang/String;)Lorg/tensorflow/lite/TensorImpl;

    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 24
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 26
    new-instance p2, Ljava/lang/StringBuilder;

    .line 28
    const-string v0, "Input error: SignatureDef signatureKey should not be null. null is only allowed if the model has a single Signature. Available Signatures: "

    .line 30
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 33
    iget-object v0, p0, Lorg/tensorflow/lite/i;->b:[Ljava/lang/String;

    .line 35
    invoke-static {v0}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    move-result-object p2

    .line 46
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 49
    throw p1
.end method

.method public e3(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 2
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

    .prologue
    .line 1
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Ljava/util/HashMap;

    .line 7
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    invoke-virtual {p0, p1, v0}, Lorg/tensorflow/lite/i;->f1([Ljava/lang/Object;Ljava/util/Map;)V

    .line 21
    return-void
.end method

.method public f1([Ljava/lang/Object;Ljava/util/Map;)V
    .locals 1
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

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/tensorflow/lite/i;->a()V

    .line 4
    iget-object v0, p0, Lorg/tensorflow/lite/i;->a:Lorg/tensorflow/lite/NativeInterpreterWrapper;

    .line 6
    invoke-virtual {v0, p1, p2}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->r([Ljava/lang/Object;Ljava/util/Map;)V

    .line 9
    return-void
.end method

.method protected finalize()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    invoke-virtual {p0}, Lorg/tensorflow/lite/i;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    invoke-super {p0}, Ljava/lang/Object;->finalize()V

    .line 7
    return-void

    .line 8
    :catchall_0
    move-exception v0

    .line 9
    invoke-super {p0}, Ljava/lang/Object;->finalize()V

    .line 12
    throw v0
.end method

.method public h2()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/tensorflow/lite/i;->a()V

    .line 4
    iget-object v0, p0, Lorg/tensorflow/lite/i;->a:Lorg/tensorflow/lite/NativeInterpreterWrapper;

    .line 6
    invoke-virtual {v0}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->h2()V

    .line 9
    return-void
.end method

.method public i4(Ljava/lang/String;)[Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "signatureKey"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/tensorflow/lite/i;->a()V

    .line 4
    iget-object v0, p0, Lorg/tensorflow/lite/i;->a:Lorg/tensorflow/lite/NativeInterpreterWrapper;

    .line 6
    invoke-virtual {v0, p1}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->i4(Ljava/lang/String;)[Ljava/lang/String;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public k4()I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/tensorflow/lite/i;->a()V

    .line 4
    iget-object v0, p0, Lorg/tensorflow/lite/i;->a:Lorg/tensorflow/lite/NativeInterpreterWrapper;

    .line 6
    invoke-virtual {v0}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->k4()I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public q2(Ljava/lang/String;)[Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "signatureKey"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/tensorflow/lite/i;->a()V

    .line 4
    iget-object v0, p0, Lorg/tensorflow/lite/i;->a:Lorg/tensorflow/lite/NativeInterpreterWrapper;

    .line 6
    invoke-virtual {v0, p1}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->q2(Ljava/lang/String;)[Ljava/lang/String;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public t3(Ljava/util/Map;Ljava/util/Map;)V
    .locals 1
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

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/tensorflow/lite/i;->a()V

    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p0, p1, p2, v0}, Lorg/tensorflow/lite/i;->X3(Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;)V

    .line 8
    return-void
.end method

.method public u3()Ljava/lang/Long;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/tensorflow/lite/i;->a()V

    .line 4
    iget-object v0, p0, Lorg/tensorflow/lite/i;->a:Lorg/tensorflow/lite/NativeInterpreterWrapper;

    .line 6
    invoke-virtual {v0}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->u3()Ljava/lang/Long;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public v4(I[I)V
    .locals 2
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

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/tensorflow/lite/i;->a()V

    .line 4
    iget-object v0, p0, Lorg/tensorflow/lite/i;->a:Lorg/tensorflow/lite/NativeInterpreterWrapper;

    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {v0, p1, p2, v1}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->d4(I[IZ)V

    .line 10
    return-void
.end method

.method public x1(I)Lorg/tensorflow/lite/l;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "inputIndex"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/tensorflow/lite/i;->a()V

    .line 4
    iget-object v0, p0, Lorg/tensorflow/lite/i;->a:Lorg/tensorflow/lite/NativeInterpreterWrapper;

    .line 6
    invoke-virtual {v0, p1}, Lorg/tensorflow/lite/NativeInterpreterWrapper;->e(I)Lorg/tensorflow/lite/TensorImpl;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method
