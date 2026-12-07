.class final Lcom/google/firebase/encoders/proto/a$a;
.super Ljava/lang/Object;
.source "AtProtobuf.java"

# interfaces
.implements Lcom/google/firebase/encoders/proto/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/firebase/encoders/proto/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# instance fields
.field private final y0:I

.field private final z0:Lcom/google/firebase/encoders/proto/d$a;


# direct methods
.method constructor <init>(ILcom/google/firebase/encoders/proto/d$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Lcom/google/firebase/encoders/proto/a$a;->y0:I

    .line 6
    iput-object p2, p0, Lcom/google/firebase/encoders/proto/a$a;->z0:Lcom/google/firebase/encoders/proto/d$a;

    .line 8
    return-void
.end method


# virtual methods
.method public annotationType()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "+",
            "Ljava/lang/annotation/Annotation;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const-class v0, Lcom/google/firebase/encoders/proto/d;

    .line 3
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 2

    .prologue
    .line 1
    if-ne p0, p1, :cond_0

    .line 3
    goto :goto_0

    .line 4
    :cond_0
    instance-of v0, p1, Lcom/google/firebase/encoders/proto/d;

    .line 6
    if-nez v0, :cond_1

    .line 8
    goto :goto_1

    .line 9
    :cond_1
    check-cast p1, Lcom/google/firebase/encoders/proto/d;

    .line 11
    iget v0, p0, Lcom/google/firebase/encoders/proto/a$a;->y0:I

    .line 13
    invoke-interface {p1}, Lcom/google/firebase/encoders/proto/d;->tag()I

    .line 16
    move-result v1

    .line 17
    if-ne v0, v1, :cond_2

    .line 19
    iget-object v0, p0, Lcom/google/firebase/encoders/proto/a$a;->z0:Lcom/google/firebase/encoders/proto/d$a;

    .line 21
    invoke-interface {p1}, Lcom/google/firebase/encoders/proto/d;->intEncoding()Lcom/google/firebase/encoders/proto/d$a;

    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_2

    .line 31
    :goto_0
    const/4 p1, 0x1

    .line 32
    return p1

    .line 33
    :cond_2
    :goto_1
    const/4 p1, 0x0

    .line 34
    return p1
.end method

.method public hashCode()I
    .locals 3

    .prologue
    .line 1
    const v0, 0xde0d66

    .line 4
    iget v1, p0, Lcom/google/firebase/encoders/proto/a$a;->y0:I

    .line 6
    xor-int/2addr v0, v1

    .line 7
    iget-object v1, p0, Lcom/google/firebase/encoders/proto/a$a;->z0:Lcom/google/firebase/encoders/proto/d$a;

    .line 9
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 12
    move-result v1

    .line 13
    const v2, 0x79ad669e

    .line 16
    xor-int/2addr v1, v2

    .line 17
    add-int/2addr v0, v1

    .line 18
    return v0
.end method

.method public intEncoding()Lcom/google/firebase/encoders/proto/d$a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/encoders/proto/a$a;->z0:Lcom/google/firebase/encoders/proto/d$a;

    .line 3
    return-object v0
.end method

.method public tag()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/firebase/encoders/proto/a$a;->y0:I

    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "@com.google.firebase.encoders.proto.Protobuf(tag="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget v1, p0, Lcom/google/firebase/encoders/proto/a$a;->y0:I

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, "intEncoding="

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget-object v1, p0, Lcom/google/firebase/encoders/proto/a$a;->z0:Lcom/google/firebase/encoders/proto/d$a;

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    const/16 v1, 0x29

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 28
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    move-result-object v0

    .line 32
    return-object v0
.end method
