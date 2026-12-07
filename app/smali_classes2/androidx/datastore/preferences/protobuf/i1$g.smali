.class final Landroidx/datastore/preferences/protobuf/i1$g;
.super Ljava/lang/Object;
.source "GeneratedMessageLite.java"

# interfaces
.implements Landroidx/datastore/preferences/protobuf/c1$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/datastore/preferences/protobuf/i1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "g"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/datastore/preferences/protobuf/c1$c<",
        "Landroidx/datastore/preferences/protobuf/i1$g;",
        ">;"
    }
.end annotation


# instance fields
.field final a:Landroidx/datastore/preferences/protobuf/p1$d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/datastore/preferences/protobuf/p1$d<",
            "*>;"
        }
    .end annotation
.end field

.field final b:I

.field final c:Landroidx/datastore/preferences/protobuf/u4$b;

.field final d:Z

.field final e:Z


# direct methods
.method constructor <init>(Landroidx/datastore/preferences/protobuf/p1$d;ILandroidx/datastore/preferences/protobuf/u4$b;ZZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/datastore/preferences/protobuf/p1$d<",
            "*>;I",
            "Landroidx/datastore/preferences/protobuf/u4$b;",
            "ZZ)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/datastore/preferences/protobuf/i1$g;->a:Landroidx/datastore/preferences/protobuf/p1$d;

    .line 6
    iput p2, p0, Landroidx/datastore/preferences/protobuf/i1$g;->b:I

    .line 8
    iput-object p3, p0, Landroidx/datastore/preferences/protobuf/i1$g;->c:Landroidx/datastore/preferences/protobuf/u4$b;

    .line 10
    iput-boolean p4, p0, Landroidx/datastore/preferences/protobuf/i1$g;->d:Z

    .line 12
    iput-boolean p5, p0, Landroidx/datastore/preferences/protobuf/i1$g;->e:Z

    .line 14
    return-void
.end method


# virtual methods
.method public a(Landroidx/datastore/preferences/protobuf/i1$g;)I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/datastore/preferences/protobuf/i1$g;->b:I

    .line 3
    iget p1, p1, Landroidx/datastore/preferences/protobuf/i1$g;->b:I

    .line 5
    sub-int/2addr v0, p1

    .line 6
    return v0
.end method

.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/datastore/preferences/protobuf/i1$g;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/datastore/preferences/protobuf/i1$g;->a(Landroidx/datastore/preferences/protobuf/i1$g;)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public getNumber()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/datastore/preferences/protobuf/i1$g;->b:I

    .line 3
    return v0
.end method

.method public l0()Landroidx/datastore/preferences/protobuf/p1$d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/datastore/preferences/protobuf/p1$d<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/i1$g;->a:Landroidx/datastore/preferences/protobuf/p1$d;

    .line 3
    return-object v0
.end method

.method public m0()Landroidx/datastore/preferences/protobuf/u4$b;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/i1$g;->c:Landroidx/datastore/preferences/protobuf/u4$b;

    .line 3
    return-object v0
.end method

.method public n0()Landroidx/datastore/preferences/protobuf/u4$c;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/i1$g;->c:Landroidx/datastore/preferences/protobuf/u4$b;

    .line 3
    invoke-virtual {v0}, Landroidx/datastore/preferences/protobuf/u4$b;->a()Landroidx/datastore/preferences/protobuf/u4$c;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public o0()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/datastore/preferences/protobuf/i1$g;->d:Z

    .line 3
    return v0
.end method

.method public p0()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/datastore/preferences/protobuf/i1$g;->e:Z

    .line 3
    return v0
.end method

.method public r1(Landroidx/datastore/preferences/protobuf/i2$a;Landroidx/datastore/preferences/protobuf/i2;)Landroidx/datastore/preferences/protobuf/i2$a;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/datastore/preferences/protobuf/i1$b;

    .line 3
    check-cast p2, Landroidx/datastore/preferences/protobuf/i1;

    .line 5
    invoke-virtual {p1, p2}, Landroidx/datastore/preferences/protobuf/i1$b;->Y0(Landroidx/datastore/preferences/protobuf/i1;)Landroidx/datastore/preferences/protobuf/i1$b;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
