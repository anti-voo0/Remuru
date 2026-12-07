.class final Lcom/google/crypto/tink/shaded/protobuf/z0;
.super Ljava/lang/Object;
.source "FieldInfo.java"

# interfaces
.implements Ljava/lang/Comparable;


# annotations
.annotation runtime Lcom/google/crypto/tink/shaded/protobuf/y;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/crypto/tink/shaded/protobuf/z0$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Comparable<",
        "Lcom/google/crypto/tink/shaded/protobuf/z0;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:Ljava/lang/reflect/Field;

.field private final b:Lcom/google/crypto/tink/shaded/protobuf/f1;

.field private final c:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field private final d:I

.field private final e:Ljava/lang/reflect/Field;

.field private final f:I

.field private final g:Z

.field private final h:Z

.field private final i:Lcom/google/crypto/tink/shaded/protobuf/c3;

.field private final j:Ljava/lang/reflect/Field;

.field private final k:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field private final l:Ljava/lang/Object;

.field private final m:Lcom/google/crypto/tink/shaded/protobuf/r1$e;


# direct methods
.method private constructor <init>(Ljava/lang/reflect/Field;ILcom/google/crypto/tink/shaded/protobuf/f1;Ljava/lang/Class;Ljava/lang/reflect/Field;IZZLcom/google/crypto/tink/shaded/protobuf/c3;Ljava/lang/Class;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/r1$e;Ljava/lang/reflect/Field;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "field",
            "fieldNumber",
            "type",
            "messageClass",
            "presenceField",
            "presenceMask",
            "required",
            "enforceUtf8",
            "oneof",
            "oneofStoredType",
            "mapDefaultEntry",
            "enumVerifier",
            "cachedSizeField"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/reflect/Field;",
            "I",
            "Lcom/google/crypto/tink/shaded/protobuf/f1;",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/reflect/Field;",
            "IZZ",
            "Lcom/google/crypto/tink/shaded/protobuf/c3;",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Object;",
            "Lcom/google/crypto/tink/shaded/protobuf/r1$e;",
            "Ljava/lang/reflect/Field;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/z0;->a:Ljava/lang/reflect/Field;

    .line 6
    iput-object p3, p0, Lcom/google/crypto/tink/shaded/protobuf/z0;->b:Lcom/google/crypto/tink/shaded/protobuf/f1;

    .line 8
    iput-object p4, p0, Lcom/google/crypto/tink/shaded/protobuf/z0;->c:Ljava/lang/Class;

    .line 10
    iput p2, p0, Lcom/google/crypto/tink/shaded/protobuf/z0;->d:I

    .line 12
    iput-object p5, p0, Lcom/google/crypto/tink/shaded/protobuf/z0;->e:Ljava/lang/reflect/Field;

    .line 14
    iput p6, p0, Lcom/google/crypto/tink/shaded/protobuf/z0;->f:I

    .line 16
    iput-boolean p7, p0, Lcom/google/crypto/tink/shaded/protobuf/z0;->g:Z

    .line 18
    iput-boolean p8, p0, Lcom/google/crypto/tink/shaded/protobuf/z0;->h:Z

    .line 20
    iput-object p9, p0, Lcom/google/crypto/tink/shaded/protobuf/z0;->i:Lcom/google/crypto/tink/shaded/protobuf/c3;

    .line 22
    iput-object p10, p0, Lcom/google/crypto/tink/shaded/protobuf/z0;->k:Ljava/lang/Class;

    .line 24
    iput-object p11, p0, Lcom/google/crypto/tink/shaded/protobuf/z0;->l:Ljava/lang/Object;

    .line 26
    iput-object p12, p0, Lcom/google/crypto/tink/shaded/protobuf/z0;->m:Lcom/google/crypto/tink/shaded/protobuf/r1$e;

    .line 28
    iput-object p13, p0, Lcom/google/crypto/tink/shaded/protobuf/z0;->j:Ljava/lang/reflect/Field;

    .line 30
    return-void
.end method

.method public static A()Lcom/google/crypto/tink/shaded/protobuf/z0$b;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/crypto/tink/shaded/protobuf/z0$b;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-object v0
.end method

.method private static a(I)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "fieldNumber"
        }
    .end annotation

    .prologue
    .line 1
    if-lez p0, :cond_0

    .line 3
    return-void

    .line 4
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 6
    const-string v1, "fieldNumber must be positive: "

    .line 8
    invoke-static {v1, p0}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 11
    move-result-object p0

    .line 12
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 15
    throw v0
.end method

.method public static c(Ljava/lang/reflect/Field;ILcom/google/crypto/tink/shaded/protobuf/f1;Ljava/lang/reflect/Field;IZLcom/google/crypto/tink/shaded/protobuf/r1$e;)Lcom/google/crypto/tink/shaded/protobuf/z0;
    .locals 15
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "field",
            "fieldNumber",
            "fieldType",
            "presenceField",
            "presenceMask",
            "enforceUtf8",
            "enumVerifier"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static/range {p1 .. p1}, Lcom/google/crypto/tink/shaded/protobuf/z0;->a(I)V

    .line 4
    const-string v0, "field"

    .line 6
    invoke-static {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/r1;->e(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    const-string v0, "fieldType"

    .line 11
    move-object/from16 v4, p2

    .line 13
    invoke-static {v4, v0}, Lcom/google/crypto/tink/shaded/protobuf/r1;->e(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    const-string v0, "presenceField"

    .line 18
    move-object/from16 v6, p3

    .line 20
    invoke-static {v6, v0}, Lcom/google/crypto/tink/shaded/protobuf/r1;->e(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 23
    invoke-static/range {p4 .. p4}, Lcom/google/crypto/tink/shaded/protobuf/z0;->y(I)Z

    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 29
    new-instance v1, Lcom/google/crypto/tink/shaded/protobuf/z0;

    .line 31
    const/4 v12, 0x0

    .line 32
    const/4 v14, 0x0

    .line 33
    const/4 v5, 0x0

    .line 34
    const/4 v8, 0x0

    .line 35
    const/4 v10, 0x0

    .line 36
    const/4 v11, 0x0

    .line 37
    move-object v2, p0

    .line 38
    move/from16 v3, p1

    .line 40
    move/from16 v7, p4

    .line 42
    move/from16 v9, p5

    .line 44
    move-object/from16 v13, p6

    .line 46
    invoke-direct/range {v1 .. v14}, Lcom/google/crypto/tink/shaded/protobuf/z0;-><init>(Ljava/lang/reflect/Field;ILcom/google/crypto/tink/shaded/protobuf/f1;Ljava/lang/Class;Ljava/lang/reflect/Field;IZZLcom/google/crypto/tink/shaded/protobuf/c3;Ljava/lang/Class;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/r1$e;Ljava/lang/reflect/Field;)V

    .line 49
    return-object v1

    .line 50
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 52
    const-string v0, "presenceMask must have exactly one bit set: "

    .line 54
    move/from16 v7, p4

    .line 56
    invoke-static {v0, v7}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 59
    move-result-object v0

    .line 60
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 63
    throw p0
.end method

.method public static d(Ljava/lang/reflect/Field;ILcom/google/crypto/tink/shaded/protobuf/f1;Z)Lcom/google/crypto/tink/shaded/protobuf/z0;
    .locals 14
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "field",
            "fieldNumber",
            "fieldType",
            "enforceUtf8"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v3, p2

    .line 3
    invoke-static {p1}, Lcom/google/crypto/tink/shaded/protobuf/z0;->a(I)V

    .line 6
    const-string v0, "field"

    .line 8
    invoke-static {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/r1;->e(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "fieldType"

    .line 13
    invoke-static {v3, v0}, Lcom/google/crypto/tink/shaded/protobuf/r1;->e(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/f1;->MESSAGE_LIST:Lcom/google/crypto/tink/shaded/protobuf/f1;

    .line 18
    if-eq v3, v0, :cond_0

    .line 20
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/f1;->GROUP_LIST:Lcom/google/crypto/tink/shaded/protobuf/f1;

    .line 22
    if-eq v3, v0, :cond_0

    .line 24
    new-instance v0, Lcom/google/crypto/tink/shaded/protobuf/z0;

    .line 26
    const/4 v12, 0x0

    .line 27
    const/4 v13, 0x0

    .line 28
    const/4 v4, 0x0

    .line 29
    const/4 v5, 0x0

    .line 30
    const/4 v6, 0x0

    .line 31
    const/4 v7, 0x0

    .line 32
    const/4 v9, 0x0

    .line 33
    const/4 v10, 0x0

    .line 34
    const/4 v11, 0x0

    .line 35
    move-object v1, p0

    .line 36
    move v2, p1

    .line 37
    move/from16 v8, p3

    .line 39
    invoke-direct/range {v0 .. v13}, Lcom/google/crypto/tink/shaded/protobuf/z0;-><init>(Ljava/lang/reflect/Field;ILcom/google/crypto/tink/shaded/protobuf/f1;Ljava/lang/Class;Ljava/lang/reflect/Field;IZZLcom/google/crypto/tink/shaded/protobuf/c3;Ljava/lang/Class;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/r1$e;Ljava/lang/reflect/Field;)V

    .line 42
    return-object v0

    .line 43
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    const-string p1, "Shouldn\'t be called for repeated message fields."

    .line 47
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    throw p0
.end method

.method public static e(Ljava/lang/reflect/Field;ILcom/google/crypto/tink/shaded/protobuf/f1;Lcom/google/crypto/tink/shaded/protobuf/r1$e;)Lcom/google/crypto/tink/shaded/protobuf/z0;
    .locals 15
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "field",
            "fieldNumber",
            "fieldType",
            "enumVerifier"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static/range {p1 .. p1}, Lcom/google/crypto/tink/shaded/protobuf/z0;->a(I)V

    .line 4
    const-string v0, "field"

    .line 6
    invoke-static {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/r1;->e(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    new-instance v1, Lcom/google/crypto/tink/shaded/protobuf/z0;

    .line 11
    const/4 v12, 0x0

    .line 12
    const/4 v14, 0x0

    .line 13
    const/4 v5, 0x0

    .line 14
    const/4 v6, 0x0

    .line 15
    const/4 v7, 0x0

    .line 16
    const/4 v8, 0x0

    .line 17
    const/4 v9, 0x0

    .line 18
    const/4 v10, 0x0

    .line 19
    const/4 v11, 0x0

    .line 20
    move-object v2, p0

    .line 21
    move/from16 v3, p1

    .line 23
    move-object/from16 v4, p2

    .line 25
    move-object/from16 v13, p3

    .line 27
    invoke-direct/range {v1 .. v14}, Lcom/google/crypto/tink/shaded/protobuf/z0;-><init>(Ljava/lang/reflect/Field;ILcom/google/crypto/tink/shaded/protobuf/f1;Ljava/lang/Class;Ljava/lang/reflect/Field;IZZLcom/google/crypto/tink/shaded/protobuf/c3;Ljava/lang/Class;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/r1$e;Ljava/lang/reflect/Field;)V

    .line 30
    return-object v1
.end method

.method public static f(Ljava/lang/reflect/Field;ILcom/google/crypto/tink/shaded/protobuf/f1;Ljava/lang/reflect/Field;IZLcom/google/crypto/tink/shaded/protobuf/r1$e;)Lcom/google/crypto/tink/shaded/protobuf/z0;
    .locals 15
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "field",
            "fieldNumber",
            "fieldType",
            "presenceField",
            "presenceMask",
            "enforceUtf8",
            "enumVerifier"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static/range {p1 .. p1}, Lcom/google/crypto/tink/shaded/protobuf/z0;->a(I)V

    .line 4
    const-string v0, "field"

    .line 6
    invoke-static {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/r1;->e(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    const-string v0, "fieldType"

    .line 11
    move-object/from16 v4, p2

    .line 13
    invoke-static {v4, v0}, Lcom/google/crypto/tink/shaded/protobuf/r1;->e(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    const-string v0, "presenceField"

    .line 18
    move-object/from16 v6, p3

    .line 20
    invoke-static {v6, v0}, Lcom/google/crypto/tink/shaded/protobuf/r1;->e(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 23
    invoke-static/range {p4 .. p4}, Lcom/google/crypto/tink/shaded/protobuf/z0;->y(I)Z

    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 29
    new-instance v1, Lcom/google/crypto/tink/shaded/protobuf/z0;

    .line 31
    const/4 v12, 0x0

    .line 32
    const/4 v14, 0x0

    .line 33
    const/4 v5, 0x0

    .line 34
    const/4 v8, 0x1

    .line 35
    const/4 v10, 0x0

    .line 36
    const/4 v11, 0x0

    .line 37
    move-object v2, p0

    .line 38
    move/from16 v3, p1

    .line 40
    move/from16 v7, p4

    .line 42
    move/from16 v9, p5

    .line 44
    move-object/from16 v13, p6

    .line 46
    invoke-direct/range {v1 .. v14}, Lcom/google/crypto/tink/shaded/protobuf/z0;-><init>(Ljava/lang/reflect/Field;ILcom/google/crypto/tink/shaded/protobuf/f1;Ljava/lang/Class;Ljava/lang/reflect/Field;IZZLcom/google/crypto/tink/shaded/protobuf/c3;Ljava/lang/Class;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/r1$e;Ljava/lang/reflect/Field;)V

    .line 49
    return-object v1

    .line 50
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 52
    const-string v0, "presenceMask must have exactly one bit set: "

    .line 54
    move/from16 v7, p4

    .line 56
    invoke-static {v0, v7}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 59
    move-result-object v0

    .line 60
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 63
    throw p0
.end method

.method public static g(Ljava/lang/reflect/Field;ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/r1$e;)Lcom/google/crypto/tink/shaded/protobuf/z0;
    .locals 15
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "field",
            "fieldNumber",
            "mapDefaultEntry",
            "enumVerifier"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "mapDefaultEntry"

    .line 3
    move-object/from16 v12, p2

    .line 5
    invoke-static {v12, v0}, Lcom/google/crypto/tink/shaded/protobuf/r1;->e(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    invoke-static/range {p1 .. p1}, Lcom/google/crypto/tink/shaded/protobuf/z0;->a(I)V

    .line 11
    const-string v0, "field"

    .line 13
    invoke-static {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/r1;->e(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    new-instance v1, Lcom/google/crypto/tink/shaded/protobuf/z0;

    .line 18
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/f1;->MAP:Lcom/google/crypto/tink/shaded/protobuf/f1;

    .line 20
    const/4 v11, 0x0

    .line 21
    const/4 v14, 0x0

    .line 22
    const/4 v5, 0x0

    .line 23
    const/4 v6, 0x0

    .line 24
    const/4 v7, 0x0

    .line 25
    const/4 v8, 0x0

    .line 26
    const/4 v9, 0x1

    .line 27
    const/4 v10, 0x0

    .line 28
    move-object v2, p0

    .line 29
    move/from16 v3, p1

    .line 31
    move-object/from16 v13, p3

    .line 33
    invoke-direct/range {v1 .. v14}, Lcom/google/crypto/tink/shaded/protobuf/z0;-><init>(Ljava/lang/reflect/Field;ILcom/google/crypto/tink/shaded/protobuf/f1;Ljava/lang/Class;Ljava/lang/reflect/Field;IZZLcom/google/crypto/tink/shaded/protobuf/c3;Ljava/lang/Class;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/r1$e;Ljava/lang/reflect/Field;)V

    .line 36
    return-object v1
.end method

.method public static h(ILcom/google/crypto/tink/shaded/protobuf/f1;Lcom/google/crypto/tink/shaded/protobuf/c3;Ljava/lang/Class;ZLcom/google/crypto/tink/shaded/protobuf/r1$e;)Lcom/google/crypto/tink/shaded/protobuf/z0;
    .locals 14
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "fieldNumber",
            "fieldType",
            "oneof",
            "oneofStoredType",
            "enforceUtf8",
            "enumVerifier"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lcom/google/crypto/tink/shaded/protobuf/f1;",
            "Lcom/google/crypto/tink/shaded/protobuf/c3;",
            "Ljava/lang/Class<",
            "*>;Z",
            "Lcom/google/crypto/tink/shaded/protobuf/r1$e;",
            ")",
            "Lcom/google/crypto/tink/shaded/protobuf/z0;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/crypto/tink/shaded/protobuf/z0;->a(I)V

    .line 4
    const-string v0, "fieldType"

    .line 6
    invoke-static {p1, v0}, Lcom/google/crypto/tink/shaded/protobuf/r1;->e(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    const-string v0, "oneof"

    .line 11
    move-object/from16 v9, p2

    .line 13
    invoke-static {v9, v0}, Lcom/google/crypto/tink/shaded/protobuf/r1;->e(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    const-string v0, "oneofStoredType"

    .line 18
    move-object/from16 v10, p3

    .line 20
    invoke-static {v10, v0}, Lcom/google/crypto/tink/shaded/protobuf/r1;->e(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 23
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/f1;->h()Z

    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 29
    new-instance v0, Lcom/google/crypto/tink/shaded/protobuf/z0;

    .line 31
    const/4 v11, 0x0

    .line 32
    const/4 v13, 0x0

    .line 33
    const/4 v1, 0x0

    .line 34
    const/4 v4, 0x0

    .line 35
    const/4 v5, 0x0

    .line 36
    const/4 v6, 0x0

    .line 37
    const/4 v7, 0x0

    .line 38
    move v2, p0

    .line 39
    move-object v3, p1

    .line 40
    move/from16 v8, p4

    .line 42
    move-object/from16 v12, p5

    .line 44
    invoke-direct/range {v0 .. v13}, Lcom/google/crypto/tink/shaded/protobuf/z0;-><init>(Ljava/lang/reflect/Field;ILcom/google/crypto/tink/shaded/protobuf/f1;Ljava/lang/Class;Ljava/lang/reflect/Field;IZZLcom/google/crypto/tink/shaded/protobuf/c3;Ljava/lang/Class;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/r1$e;Ljava/lang/reflect/Field;)V

    .line 47
    return-object v0

    .line 48
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 50
    new-instance v1, Ljava/lang/StringBuilder;

    .line 52
    const-string v2, "Oneof is only supported for scalar fields. Field "

    .line 54
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 57
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 60
    const-string v2, " is of type "

    .line 62
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 68
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    move-result-object v1

    .line 72
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 75
    throw v0
.end method

.method public static i(Ljava/lang/reflect/Field;ILcom/google/crypto/tink/shaded/protobuf/f1;Ljava/lang/reflect/Field;)Lcom/google/crypto/tink/shaded/protobuf/z0;
    .locals 14
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "field",
            "fieldNumber",
            "fieldType",
            "cachedSizeField"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v3, p2

    .line 3
    invoke-static {p1}, Lcom/google/crypto/tink/shaded/protobuf/z0;->a(I)V

    .line 6
    const-string v0, "field"

    .line 8
    invoke-static {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/r1;->e(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "fieldType"

    .line 13
    invoke-static {v3, v0}, Lcom/google/crypto/tink/shaded/protobuf/r1;->e(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/f1;->MESSAGE_LIST:Lcom/google/crypto/tink/shaded/protobuf/f1;

    .line 18
    if-eq v3, v0, :cond_0

    .line 20
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/f1;->GROUP_LIST:Lcom/google/crypto/tink/shaded/protobuf/f1;

    .line 22
    if-eq v3, v0, :cond_0

    .line 24
    new-instance v0, Lcom/google/crypto/tink/shaded/protobuf/z0;

    .line 26
    const/4 v11, 0x0

    .line 27
    const/4 v12, 0x0

    .line 28
    const/4 v4, 0x0

    .line 29
    const/4 v5, 0x0

    .line 30
    const/4 v6, 0x0

    .line 31
    const/4 v7, 0x0

    .line 32
    const/4 v8, 0x0

    .line 33
    const/4 v9, 0x0

    .line 34
    const/4 v10, 0x0

    .line 35
    move-object v1, p0

    .line 36
    move v2, p1

    .line 37
    move-object/from16 v13, p3

    .line 39
    invoke-direct/range {v0 .. v13}, Lcom/google/crypto/tink/shaded/protobuf/z0;-><init>(Ljava/lang/reflect/Field;ILcom/google/crypto/tink/shaded/protobuf/f1;Ljava/lang/Class;Ljava/lang/reflect/Field;IZZLcom/google/crypto/tink/shaded/protobuf/c3;Ljava/lang/Class;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/r1$e;Ljava/lang/reflect/Field;)V

    .line 42
    return-object v0

    .line 43
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    const-string p1, "Shouldn\'t be called for repeated message fields."

    .line 47
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    throw p0
.end method

.method public static j(Ljava/lang/reflect/Field;ILcom/google/crypto/tink/shaded/protobuf/f1;Lcom/google/crypto/tink/shaded/protobuf/r1$e;Ljava/lang/reflect/Field;)Lcom/google/crypto/tink/shaded/protobuf/z0;
    .locals 15
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "field",
            "fieldNumber",
            "fieldType",
            "enumVerifier",
            "cachedSizeField"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static/range {p1 .. p1}, Lcom/google/crypto/tink/shaded/protobuf/z0;->a(I)V

    .line 4
    const-string v0, "field"

    .line 6
    invoke-static {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/r1;->e(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    new-instance v1, Lcom/google/crypto/tink/shaded/protobuf/z0;

    .line 11
    const/4 v11, 0x0

    .line 12
    const/4 v12, 0x0

    .line 13
    const/4 v5, 0x0

    .line 14
    const/4 v6, 0x0

    .line 15
    const/4 v7, 0x0

    .line 16
    const/4 v8, 0x0

    .line 17
    const/4 v9, 0x0

    .line 18
    const/4 v10, 0x0

    .line 19
    move-object v2, p0

    .line 20
    move/from16 v3, p1

    .line 22
    move-object/from16 v4, p2

    .line 24
    move-object/from16 v13, p3

    .line 26
    move-object/from16 v14, p4

    .line 28
    invoke-direct/range {v1 .. v14}, Lcom/google/crypto/tink/shaded/protobuf/z0;-><init>(Ljava/lang/reflect/Field;ILcom/google/crypto/tink/shaded/protobuf/f1;Ljava/lang/Class;Ljava/lang/reflect/Field;IZZLcom/google/crypto/tink/shaded/protobuf/c3;Ljava/lang/Class;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/r1$e;Ljava/lang/reflect/Field;)V

    .line 31
    return-object v1
.end method

.method public static k(Ljava/lang/reflect/Field;ILcom/google/crypto/tink/shaded/protobuf/f1;Ljava/lang/Class;)Lcom/google/crypto/tink/shaded/protobuf/z0;
    .locals 15
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "field",
            "fieldNumber",
            "fieldType",
            "messageClass"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/reflect/Field;",
            "I",
            "Lcom/google/crypto/tink/shaded/protobuf/f1;",
            "Ljava/lang/Class<",
            "*>;)",
            "Lcom/google/crypto/tink/shaded/protobuf/z0;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static/range {p1 .. p1}, Lcom/google/crypto/tink/shaded/protobuf/z0;->a(I)V

    .line 4
    const-string v0, "field"

    .line 6
    invoke-static {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/r1;->e(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    const-string v0, "fieldType"

    .line 11
    move-object/from16 v4, p2

    .line 13
    invoke-static {v4, v0}, Lcom/google/crypto/tink/shaded/protobuf/r1;->e(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    const-string v0, "messageClass"

    .line 18
    move-object/from16 v5, p3

    .line 20
    invoke-static {v5, v0}, Lcom/google/crypto/tink/shaded/protobuf/r1;->e(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 23
    new-instance v1, Lcom/google/crypto/tink/shaded/protobuf/z0;

    .line 25
    const/4 v13, 0x0

    .line 26
    const/4 v14, 0x0

    .line 27
    const/4 v6, 0x0

    .line 28
    const/4 v7, 0x0

    .line 29
    const/4 v8, 0x0

    .line 30
    const/4 v9, 0x0

    .line 31
    const/4 v10, 0x0

    .line 32
    const/4 v11, 0x0

    .line 33
    const/4 v12, 0x0

    .line 34
    move-object v2, p0

    .line 35
    move/from16 v3, p1

    .line 37
    invoke-direct/range {v1 .. v14}, Lcom/google/crypto/tink/shaded/protobuf/z0;-><init>(Ljava/lang/reflect/Field;ILcom/google/crypto/tink/shaded/protobuf/f1;Ljava/lang/Class;Ljava/lang/reflect/Field;IZZLcom/google/crypto/tink/shaded/protobuf/c3;Ljava/lang/Class;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/r1$e;Ljava/lang/reflect/Field;)V

    .line 40
    return-object v1
.end method

.method private static y(I)Z
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "value"
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    add-int/lit8 v0, p0, -0x1

    .line 5
    and-int/2addr p0, v0

    .line 6
    if-nez p0, :cond_0

    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method


# virtual methods
.method public b(Lcom/google/crypto/tink/shaded/protobuf/z0;)I
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "o"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z0;->d:I

    .line 3
    iget p1, p1, Lcom/google/crypto/tink/shaded/protobuf/z0;->d:I

    .line 5
    sub-int/2addr v0, p1

    .line 6
    return v0
.end method

.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            "o"
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Lcom/google/crypto/tink/shaded/protobuf/z0;

    .line 3
    invoke-virtual {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/z0;->b(Lcom/google/crypto/tink/shaded/protobuf/z0;)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public l()Ljava/lang/reflect/Field;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z0;->j:Ljava/lang/reflect/Field;

    .line 3
    return-object v0
.end method

.method public m()Lcom/google/crypto/tink/shaded/protobuf/r1$e;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z0;->m:Lcom/google/crypto/tink/shaded/protobuf/r1$e;

    .line 3
    return-object v0
.end method

.method public n()Ljava/lang/reflect/Field;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z0;->a:Ljava/lang/reflect/Field;

    .line 3
    return-object v0
.end method

.method public o()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z0;->d:I

    .line 3
    return v0
.end method

.method public p()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z0;->c:Ljava/lang/Class;

    .line 3
    return-object v0
.end method

.method public q()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z0;->l:Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method public r()Ljava/lang/Class;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/z0$a;->a:[I

    .line 3
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/z0;->b:Lcom/google/crypto/tink/shaded/protobuf/f1;

    .line 5
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 8
    move-result v1

    .line 9
    aget v0, v0, v1

    .line 11
    const/4 v1, 0x1

    .line 12
    if-eq v0, v1, :cond_1

    .line 14
    const/4 v1, 0x2

    .line 15
    if-eq v0, v1, :cond_1

    .line 17
    const/4 v1, 0x3

    .line 18
    if-eq v0, v1, :cond_0

    .line 20
    const/4 v1, 0x4

    .line 21
    if-eq v0, v1, :cond_0

    .line 23
    const/4 v0, 0x0

    .line 24
    return-object v0

    .line 25
    :cond_0
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z0;->c:Ljava/lang/Class;

    .line 27
    return-object v0

    .line 28
    :cond_1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z0;->a:Ljava/lang/reflect/Field;

    .line 30
    if-eqz v0, :cond_2

    .line 32
    invoke-virtual {v0}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    .line 35
    move-result-object v0

    .line 36
    return-object v0

    .line 37
    :cond_2
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z0;->k:Ljava/lang/Class;

    .line 39
    return-object v0
.end method

.method public s()Lcom/google/crypto/tink/shaded/protobuf/c3;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z0;->i:Lcom/google/crypto/tink/shaded/protobuf/c3;

    .line 3
    return-object v0
.end method

.method public t()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z0;->k:Ljava/lang/Class;

    .line 3
    return-object v0
.end method

.method public u()Ljava/lang/reflect/Field;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z0;->e:Ljava/lang/reflect/Field;

    .line 3
    return-object v0
.end method

.method public v()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z0;->f:I

    .line 3
    return v0
.end method

.method public w()Lcom/google/crypto/tink/shaded/protobuf/f1;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z0;->b:Lcom/google/crypto/tink/shaded/protobuf/f1;

    .line 3
    return-object v0
.end method

.method public x()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z0;->h:Z

    .line 3
    return v0
.end method

.method public z()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z0;->g:Z

    .line 3
    return v0
.end method
