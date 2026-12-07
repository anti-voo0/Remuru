.class Landroidx/versionedparcelable/f;
.super Landroidx/versionedparcelable/VersionedParcel;
.source "VersionedParcelStream.java"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/versionedparcelable/f$b;
    }
.end annotation


# static fields
.field private static final C:Ljava/nio/charset/Charset;

.field private static final D:I = 0x0

.field private static final E:I = 0x1

.field private static final F:I = 0x2

.field private static final G:I = 0x3

.field private static final H:I = 0x4

.field private static final I:I = 0x5

.field private static final J:I = 0x6

.field private static final K:I = 0x7

.field private static final L:I = 0x8

.field private static final M:I = 0x9

.field private static final N:I = 0xa

.field private static final O:I = 0xb

.field private static final P:I = 0xc

.field private static final Q:I = 0xd

.field private static final R:I = 0xe


# instance fields
.field private A:I

.field B:I

.field private final t:Ljava/io/DataInputStream;

.field private final u:Ljava/io/DataOutputStream;

.field private v:Ljava/io/DataInputStream;

.field private w:Ljava/io/DataOutputStream;

.field private x:Landroidx/versionedparcelable/f$b;

.field private y:Z

.field z:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const-string v0, "UTF-16"

    .line 3
    invoke-static {v0}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Landroidx/versionedparcelable/f;->C:Ljava/nio/charset/Charset;

    .line 9
    return-void
.end method

.method public constructor <init>(Ljava/io/InputStream;Ljava/io/OutputStream;)V
    .locals 6

    .prologue
    .line 1
    new-instance v3, Landroidx/collection/a;

    invoke-direct {v3}, Landroidx/collection/a;-><init>()V

    new-instance v4, Landroidx/collection/a;

    invoke-direct {v4}, Landroidx/collection/a;-><init>()V

    new-instance v5, Landroidx/collection/a;

    invoke-direct {v5}, Landroidx/collection/a;-><init>()V

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v5}, Landroidx/versionedparcelable/f;-><init>(Ljava/io/InputStream;Ljava/io/OutputStream;Landroidx/collection/a;Landroidx/collection/a;Landroidx/collection/a;)V

    return-void
.end method

.method private constructor <init>(Ljava/io/InputStream;Ljava/io/OutputStream;Landroidx/collection/a;Landroidx/collection/a;Landroidx/collection/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/InputStream;",
            "Ljava/io/OutputStream;",
            "Landroidx/collection/a<",
            "Ljava/lang/String;",
            "Ljava/lang/reflect/Method;",
            ">;",
            "Landroidx/collection/a<",
            "Ljava/lang/String;",
            "Ljava/lang/reflect/Method;",
            ">;",
            "Landroidx/collection/a<",
            "Ljava/lang/String;",
            "Ljava/lang/Class;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0, p3, p4, p5}, Landroidx/versionedparcelable/VersionedParcel;-><init>(Landroidx/collection/a;Landroidx/collection/a;Landroidx/collection/a;)V

    const/4 p3, 0x0

    .line 3
    iput p3, p0, Landroidx/versionedparcelable/f;->z:I

    const/4 p3, -0x1

    .line 4
    iput p3, p0, Landroidx/versionedparcelable/f;->A:I

    .line 5
    iput p3, p0, Landroidx/versionedparcelable/f;->B:I

    const/4 p3, 0x0

    if-eqz p1, :cond_0

    .line 6
    new-instance p4, Ljava/io/DataInputStream;

    new-instance p5, Landroidx/versionedparcelable/f$a;

    invoke-direct {p5, p0, p1}, Landroidx/versionedparcelable/f$a;-><init>(Landroidx/versionedparcelable/f;Ljava/io/InputStream;)V

    invoke-direct {p4, p5}, Ljava/io/DataInputStream;-><init>(Ljava/io/InputStream;)V

    goto :goto_0

    :cond_0
    move-object p4, p3

    :goto_0
    iput-object p4, p0, Landroidx/versionedparcelable/f;->t:Ljava/io/DataInputStream;

    if-eqz p2, :cond_1

    .line 7
    new-instance p3, Ljava/io/DataOutputStream;

    invoke-direct {p3, p2}, Ljava/io/DataOutputStream;-><init>(Ljava/io/OutputStream;)V

    :cond_1
    iput-object p3, p0, Landroidx/versionedparcelable/f;->u:Ljava/io/DataOutputStream;

    .line 8
    iput-object p4, p0, Landroidx/versionedparcelable/f;->v:Ljava/io/DataInputStream;

    .line 9
    iput-object p3, p0, Landroidx/versionedparcelable/f;->w:Ljava/io/DataOutputStream;

    return-void
.end method

.method private o1(ILjava/lang/String;Landroid/os/Bundle;)V
    .locals 2

    .prologue
    .line 1
    packed-switch p1, :pswitch_data_0

    .line 4
    new-instance p2, Ljava/lang/RuntimeException;

    .line 6
    const-string p3, "Unknown type "

    .line 8
    invoke-static {p3, p1}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 11
    move-result-object p1

    .line 12
    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 15
    throw p2

    .line 16
    :pswitch_0
    invoke-virtual {p0}, Landroidx/versionedparcelable/VersionedParcel;->I()[F

    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p3, p2, p1}, Landroid/os/Bundle;->putFloatArray(Ljava/lang/String;[F)V

    .line 23
    return-void

    .line 24
    :pswitch_1
    invoke-virtual {p0}, Landroidx/versionedparcelable/f;->G()F

    .line 27
    move-result p1

    .line 28
    invoke-virtual {p3, p2, p1}, Landroid/os/Bundle;->putFloat(Ljava/lang/String;F)V

    .line 31
    return-void

    .line 32
    :pswitch_2
    invoke-virtual {p0}, Landroidx/versionedparcelable/VersionedParcel;->S()[J

    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p3, p2, p1}, Landroid/os/BaseBundle;->putLongArray(Ljava/lang/String;[J)V

    .line 39
    return-void

    .line 40
    :pswitch_3
    invoke-virtual {p0}, Landroidx/versionedparcelable/f;->Q()J

    .line 43
    move-result-wide v0

    .line 44
    invoke-virtual {p3, p2, v0, v1}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 47
    return-void

    .line 48
    :pswitch_4
    invoke-virtual {p0}, Landroidx/versionedparcelable/VersionedParcel;->N()[I

    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {p3, p2, p1}, Landroid/os/BaseBundle;->putIntArray(Ljava/lang/String;[I)V

    .line 55
    return-void

    .line 56
    :pswitch_5
    invoke-virtual {p0}, Landroidx/versionedparcelable/f;->L()I

    .line 59
    move-result p1

    .line 60
    invoke-virtual {p3, p2, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 63
    return-void

    .line 64
    :pswitch_6
    invoke-virtual {p0}, Landroidx/versionedparcelable/VersionedParcel;->A()[D

    .line 67
    move-result-object p1

    .line 68
    invoke-virtual {p3, p2, p1}, Landroid/os/BaseBundle;->putDoubleArray(Ljava/lang/String;[D)V

    .line 71
    return-void

    .line 72
    :pswitch_7
    invoke-virtual {p0}, Landroidx/versionedparcelable/f;->y()D

    .line 75
    move-result-wide v0

    .line 76
    invoke-virtual {p3, p2, v0, v1}, Landroid/os/BaseBundle;->putDouble(Ljava/lang/String;D)V

    .line 79
    return-void

    .line 80
    :pswitch_8
    invoke-virtual {p0}, Landroidx/versionedparcelable/VersionedParcel;->n()[Z

    .line 83
    move-result-object p1

    .line 84
    invoke-virtual {p3, p2, p1}, Landroid/os/BaseBundle;->putBooleanArray(Ljava/lang/String;[Z)V

    .line 87
    return-void

    .line 88
    :pswitch_9
    invoke-virtual {p0}, Landroidx/versionedparcelable/f;->l()Z

    .line 91
    move-result p1

    .line 92
    invoke-virtual {p3, p2, p1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 95
    return-void

    .line 96
    :pswitch_a
    const/4 p1, 0x0

    .line 97
    new-array p1, p1, [Ljava/lang/String;

    .line 99
    invoke-virtual {p0, p1}, Landroidx/versionedparcelable/VersionedParcel;->j([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 102
    move-result-object p1

    .line 103
    check-cast p1, [Ljava/lang/String;

    .line 105
    invoke-virtual {p3, p2, p1}, Landroid/os/BaseBundle;->putStringArray(Ljava/lang/String;[Ljava/lang/String;)V

    .line 108
    return-void

    .line 109
    :pswitch_b
    invoke-virtual {p0}, Landroidx/versionedparcelable/f;->c0()Ljava/lang/String;

    .line 112
    move-result-object p1

    .line 113
    invoke-virtual {p3, p2, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 116
    return-void

    .line 117
    :pswitch_c
    invoke-virtual {p0}, Landroidx/versionedparcelable/f;->p()Landroid/os/Bundle;

    .line 120
    move-result-object p1

    .line 121
    invoke-virtual {p3, p2, p1}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 124
    return-void

    .line 125
    :pswitch_d
    invoke-virtual {p0}, Landroidx/versionedparcelable/f;->p()Landroid/os/Bundle;

    .line 128
    move-result-object p1

    .line 129
    invoke-virtual {p3, p2, p1}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 132
    return-void

    .line 133
    :pswitch_e
    const/4 p1, 0x0

    .line 134
    invoke-virtual {p3, p2, p1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 137
    return-void

    .line 1
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private p1(Ljava/lang/Object;)V
    .locals 3

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-virtual {p0, p1}, Landroidx/versionedparcelable/f;->L0(I)V

    .line 7
    return-void

    .line 8
    :cond_0
    instance-of v0, p1, Landroid/os/Bundle;

    .line 10
    if-eqz v0, :cond_1

    .line 12
    const/4 v0, 0x1

    .line 13
    invoke-virtual {p0, v0}, Landroidx/versionedparcelable/f;->L0(I)V

    .line 16
    check-cast p1, Landroid/os/Bundle;

    .line 18
    invoke-virtual {p0, p1}, Landroidx/versionedparcelable/f;->q0(Landroid/os/Bundle;)V

    .line 21
    return-void

    .line 22
    :cond_1
    instance-of v0, p1, Ljava/lang/String;

    .line 24
    if-eqz v0, :cond_2

    .line 26
    const/4 v0, 0x3

    .line 27
    invoke-virtual {p0, v0}, Landroidx/versionedparcelable/f;->L0(I)V

    .line 30
    check-cast p1, Ljava/lang/String;

    .line 32
    invoke-virtual {p0, p1}, Landroidx/versionedparcelable/f;->e1(Ljava/lang/String;)V

    .line 35
    return-void

    .line 36
    :cond_2
    instance-of v0, p1, [Ljava/lang/String;

    .line 38
    if-eqz v0, :cond_3

    .line 40
    const/4 v0, 0x4

    .line 41
    invoke-virtual {p0, v0}, Landroidx/versionedparcelable/f;->L0(I)V

    .line 44
    check-cast p1, [Ljava/lang/String;

    .line 46
    invoke-virtual {p0, p1}, Landroidx/versionedparcelable/VersionedParcel;->k0([Ljava/lang/Object;)V

    .line 49
    return-void

    .line 50
    :cond_3
    instance-of v0, p1, Ljava/lang/Boolean;

    .line 52
    if-eqz v0, :cond_4

    .line 54
    const/4 v0, 0x5

    .line 55
    invoke-virtual {p0, v0}, Landroidx/versionedparcelable/f;->L0(I)V

    .line 58
    check-cast p1, Ljava/lang/Boolean;

    .line 60
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 63
    move-result p1

    .line 64
    invoke-virtual {p0, p1}, Landroidx/versionedparcelable/f;->m0(Z)V

    .line 67
    return-void

    .line 68
    :cond_4
    instance-of v0, p1, [Z

    .line 70
    if-eqz v0, :cond_5

    .line 72
    const/4 v0, 0x6

    .line 73
    invoke-virtual {p0, v0}, Landroidx/versionedparcelable/f;->L0(I)V

    .line 76
    check-cast p1, [Z

    .line 78
    invoke-virtual {p0, p1}, Landroidx/versionedparcelable/VersionedParcel;->o0([Z)V

    .line 81
    return-void

    .line 82
    :cond_5
    instance-of v0, p1, Ljava/lang/Double;

    .line 84
    if-eqz v0, :cond_6

    .line 86
    const/4 v0, 0x7

    .line 87
    invoke-virtual {p0, v0}, Landroidx/versionedparcelable/f;->L0(I)V

    .line 90
    check-cast p1, Ljava/lang/Double;

    .line 92
    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    .line 95
    move-result-wide v0

    .line 96
    invoke-virtual {p0, v0, v1}, Landroidx/versionedparcelable/f;->C0(D)V

    .line 99
    return-void

    .line 100
    :cond_6
    instance-of v0, p1, [D

    .line 102
    if-eqz v0, :cond_7

    .line 104
    const/16 v0, 0x8

    .line 106
    invoke-virtual {p0, v0}, Landroidx/versionedparcelable/f;->L0(I)V

    .line 109
    check-cast p1, [D

    .line 111
    invoke-virtual {p0, p1}, Landroidx/versionedparcelable/VersionedParcel;->E0([D)V

    .line 114
    return-void

    .line 115
    :cond_7
    instance-of v0, p1, Ljava/lang/Integer;

    .line 117
    if-eqz v0, :cond_8

    .line 119
    const/16 v0, 0x9

    .line 121
    invoke-virtual {p0, v0}, Landroidx/versionedparcelable/f;->L0(I)V

    .line 124
    check-cast p1, Ljava/lang/Integer;

    .line 126
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 129
    move-result p1

    .line 130
    invoke-virtual {p0, p1}, Landroidx/versionedparcelable/f;->L0(I)V

    .line 133
    return-void

    .line 134
    :cond_8
    instance-of v0, p1, [I

    .line 136
    if-eqz v0, :cond_9

    .line 138
    const/16 v0, 0xa

    .line 140
    invoke-virtual {p0, v0}, Landroidx/versionedparcelable/f;->L0(I)V

    .line 143
    check-cast p1, [I

    .line 145
    invoke-virtual {p0, p1}, Landroidx/versionedparcelable/VersionedParcel;->N0([I)V

    .line 148
    return-void

    .line 149
    :cond_9
    instance-of v0, p1, Ljava/lang/Long;

    .line 151
    if-eqz v0, :cond_a

    .line 153
    const/16 v0, 0xb

    .line 155
    invoke-virtual {p0, v0}, Landroidx/versionedparcelable/f;->L0(I)V

    .line 158
    check-cast p1, Ljava/lang/Long;

    .line 160
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 163
    move-result-wide v0

    .line 164
    invoke-virtual {p0, v0, v1}, Landroidx/versionedparcelable/f;->Q0(J)V

    .line 167
    return-void

    .line 168
    :cond_a
    instance-of v0, p1, [J

    .line 170
    if-eqz v0, :cond_b

    .line 172
    const/16 v0, 0xc

    .line 174
    invoke-virtual {p0, v0}, Landroidx/versionedparcelable/f;->L0(I)V

    .line 177
    check-cast p1, [J

    .line 179
    invoke-virtual {p0, p1}, Landroidx/versionedparcelable/VersionedParcel;->S0([J)V

    .line 182
    return-void

    .line 183
    :cond_b
    instance-of v0, p1, Ljava/lang/Float;

    .line 185
    if-eqz v0, :cond_c

    .line 187
    const/16 v0, 0xd

    .line 189
    invoke-virtual {p0, v0}, Landroidx/versionedparcelable/f;->L0(I)V

    .line 192
    check-cast p1, Ljava/lang/Float;

    .line 194
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 197
    move-result p1

    .line 198
    invoke-virtual {p0, p1}, Landroidx/versionedparcelable/f;->H0(F)V

    .line 201
    return-void

    .line 202
    :cond_c
    instance-of v0, p1, [F

    .line 204
    if-eqz v0, :cond_d

    .line 206
    const/16 v0, 0xe

    .line 208
    invoke-virtual {p0, v0}, Landroidx/versionedparcelable/f;->L0(I)V

    .line 211
    check-cast p1, [F

    .line 213
    invoke-virtual {p0, p1}, Landroidx/versionedparcelable/VersionedParcel;->J0([F)V

    .line 216
    return-void

    .line 217
    :cond_d
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 219
    new-instance v1, Ljava/lang/StringBuilder;

    .line 221
    const-string v2, "Unsupported type "

    .line 223
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 226
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 229
    move-result-object p1

    .line 230
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 233
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 236
    move-result-object p1

    .line 237
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 240
    throw v0
.end method


# virtual methods
.method public C0(D)V
    .locals 1

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Landroidx/versionedparcelable/f;->w:Ljava/io/DataOutputStream;

    .line 3
    invoke-virtual {v0, p1, p2}, Ljava/io/DataOutputStream;->writeDouble(D)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    return-void

    .line 7
    :catch_0
    move-exception p1

    .line 8
    new-instance p2, Landroidx/versionedparcelable/VersionedParcel$ParcelException;

    .line 10
    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 13
    throw p2
.end method

.method public F(I)Z
    .locals 4

    .prologue
    .line 1
    :goto_0
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget v1, p0, Landroidx/versionedparcelable/f;->A:I

    .line 4
    if-ne v1, p1, :cond_0

    .line 6
    const/4 p1, 0x1

    .line 7
    return p1

    .line 8
    :cond_0
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 11
    move-result-object v1

    .line 12
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v1, v2}, Ljava/lang/String;->compareTo(Ljava/lang/String;)I

    .line 19
    move-result v1

    .line 20
    if-lez v1, :cond_1

    .line 22
    return v0

    .line 23
    :cond_1
    iget v1, p0, Landroidx/versionedparcelable/f;->z:I

    .line 25
    iget v2, p0, Landroidx/versionedparcelable/f;->B:I

    .line 27
    if-ge v1, v2, :cond_2

    .line 29
    iget-object v3, p0, Landroidx/versionedparcelable/f;->t:Ljava/io/DataInputStream;

    .line 31
    sub-int/2addr v2, v1

    .line 32
    int-to-long v1, v2

    .line 33
    invoke-virtual {v3, v1, v2}, Ljava/io/InputStream;->skip(J)J

    .line 36
    :cond_2
    const/4 v1, -0x1

    .line 37
    iput v1, p0, Landroidx/versionedparcelable/f;->B:I

    .line 39
    iget-object v1, p0, Landroidx/versionedparcelable/f;->t:Ljava/io/DataInputStream;

    .line 41
    invoke-virtual {v1}, Ljava/io/DataInputStream;->readInt()I

    .line 44
    move-result v1

    .line 45
    iput v0, p0, Landroidx/versionedparcelable/f;->z:I

    .line 47
    const v2, 0xffff

    .line 50
    and-int v3, v1, v2

    .line 52
    if-ne v3, v2, :cond_3

    .line 54
    iget-object v3, p0, Landroidx/versionedparcelable/f;->t:Ljava/io/DataInputStream;

    .line 56
    invoke-virtual {v3}, Ljava/io/DataInputStream;->readInt()I

    .line 59
    move-result v3

    .line 60
    :cond_3
    shr-int/lit8 v1, v1, 0x10

    .line 62
    and-int/2addr v1, v2

    .line 63
    iput v1, p0, Landroidx/versionedparcelable/f;->A:I

    .line 65
    iput v3, p0, Landroidx/versionedparcelable/f;->B:I
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 67
    goto :goto_0

    .line 68
    :catch_0
    return v0
.end method

.method public G()F
    .locals 2

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Landroidx/versionedparcelable/f;->v:Ljava/io/DataInputStream;

    .line 3
    invoke-virtual {v0}, Ljava/io/DataInputStream;->readFloat()F

    .line 6
    move-result v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    return v0

    .line 8
    :catch_0
    move-exception v0

    .line 9
    new-instance v1, Landroidx/versionedparcelable/VersionedParcel$ParcelException;

    .line 11
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 14
    throw v1
.end method

.method public H0(F)V
    .locals 1

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Landroidx/versionedparcelable/f;->w:Ljava/io/DataOutputStream;

    .line 3
    invoke-virtual {v0, p1}, Ljava/io/DataOutputStream;->writeFloat(F)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    return-void

    .line 7
    :catch_0
    move-exception p1

    .line 8
    new-instance v0, Landroidx/versionedparcelable/VersionedParcel$ParcelException;

    .line 10
    invoke-direct {v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 13
    throw v0
.end method

.method public L()I
    .locals 2

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Landroidx/versionedparcelable/f;->v:Ljava/io/DataInputStream;

    .line 3
    invoke-virtual {v0}, Ljava/io/DataInputStream;->readInt()I

    .line 6
    move-result v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    return v0

    .line 8
    :catch_0
    move-exception v0

    .line 9
    new-instance v1, Landroidx/versionedparcelable/VersionedParcel$ParcelException;

    .line 11
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 14
    throw v1
.end method

.method public L0(I)V
    .locals 1

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Landroidx/versionedparcelable/f;->w:Ljava/io/DataOutputStream;

    .line 3
    invoke-virtual {v0, p1}, Ljava/io/DataOutputStream;->writeInt(I)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    return-void

    .line 7
    :catch_0
    move-exception p1

    .line 8
    new-instance v0, Landroidx/versionedparcelable/VersionedParcel$ParcelException;

    .line 10
    invoke-direct {v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 13
    throw v0
.end method

.method public Q()J
    .locals 2

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Landroidx/versionedparcelable/f;->v:Ljava/io/DataInputStream;

    .line 3
    invoke-virtual {v0}, Ljava/io/DataInputStream;->readLong()J

    .line 6
    move-result-wide v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    return-wide v0

    .line 8
    :catch_0
    move-exception v0

    .line 9
    new-instance v1, Landroidx/versionedparcelable/VersionedParcel$ParcelException;

    .line 11
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 14
    throw v1
.end method

.method public Q0(J)V
    .locals 1

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Landroidx/versionedparcelable/f;->w:Ljava/io/DataOutputStream;

    .line 3
    invoke-virtual {v0, p1, p2}, Ljava/io/DataOutputStream;->writeLong(J)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    return-void

    .line 7
    :catch_0
    move-exception p1

    .line 8
    new-instance p2, Landroidx/versionedparcelable/VersionedParcel$ParcelException;

    .line 10
    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 13
    throw p2
.end method

.method public V()Landroid/os/Parcelable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Landroid/os/Parcelable;",
            ">()TT;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public W0(Landroid/os/Parcelable;)V
    .locals 1

    .prologue
    .line 1
    iget-boolean p1, p0, Landroidx/versionedparcelable/f;->y:Z

    .line 3
    if-eqz p1, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    .line 8
    const-string v0, "Parcelables cannot be written to an OutputStream"

    .line 10
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 13
    throw p1
.end method

.method public a()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/versionedparcelable/f;->x:Landroidx/versionedparcelable/f$b;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    :try_start_0
    iget-object v0, v0, Landroidx/versionedparcelable/f$b;->a:Ljava/io/ByteArrayOutputStream;

    .line 7
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->size()I

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    iget-object v0, p0, Landroidx/versionedparcelable/f;->x:Landroidx/versionedparcelable/f$b;

    .line 15
    invoke-virtual {v0}, Landroidx/versionedparcelable/f$b;->a()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    goto :goto_0

    .line 19
    :catch_0
    move-exception v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    :goto_0
    const/4 v0, 0x0

    .line 22
    iput-object v0, p0, Landroidx/versionedparcelable/f;->x:Landroidx/versionedparcelable/f$b;

    .line 24
    return-void

    .line 25
    :goto_1
    new-instance v1, Landroidx/versionedparcelable/VersionedParcel$ParcelException;

    .line 27
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 30
    throw v1

    .line 31
    :cond_1
    return-void
.end method

.method protected c()Landroidx/versionedparcelable/VersionedParcel;
    .locals 6

    .prologue
    .line 1
    new-instance v0, Landroidx/versionedparcelable/f;

    .line 3
    iget-object v1, p0, Landroidx/versionedparcelable/f;->v:Ljava/io/DataInputStream;

    .line 5
    iget-object v2, p0, Landroidx/versionedparcelable/f;->w:Ljava/io/DataOutputStream;

    .line 7
    iget-object v3, p0, Landroidx/versionedparcelable/VersionedParcel;->a:Landroidx/collection/a;

    .line 9
    iget-object v4, p0, Landroidx/versionedparcelable/VersionedParcel;->b:Landroidx/collection/a;

    .line 11
    iget-object v5, p0, Landroidx/versionedparcelable/VersionedParcel;->c:Landroidx/collection/a;

    .line 13
    invoke-direct/range {v0 .. v5}, Landroidx/versionedparcelable/f;-><init>(Ljava/io/InputStream;Ljava/io/OutputStream;Landroidx/collection/a;Landroidx/collection/a;Landroidx/collection/a;)V

    .line 16
    return-object v0
.end method

.method public c0()Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Landroidx/versionedparcelable/f;->v:Ljava/io/DataInputStream;

    .line 3
    invoke-virtual {v0}, Ljava/io/DataInputStream;->readInt()I

    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 9
    new-array v0, v0, [B

    .line 11
    iget-object v1, p0, Landroidx/versionedparcelable/f;->v:Ljava/io/DataInputStream;

    .line 13
    invoke-virtual {v1, v0}, Ljava/io/DataInputStream;->readFully([B)V

    .line 16
    new-instance v1, Ljava/lang/String;

    .line 18
    sget-object v2, Landroidx/versionedparcelable/f;->C:Ljava/nio/charset/Charset;

    .line 20
    invoke-direct {v1, v0, v2}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    return-object v1

    .line 24
    :catch_0
    move-exception v0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v0, 0x0

    .line 27
    return-object v0

    .line 28
    :goto_0
    new-instance v1, Landroidx/versionedparcelable/VersionedParcel$ParcelException;

    .line 30
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 33
    throw v1
.end method

.method public e0()Landroid/os/IBinder;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public e1(Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    :try_start_0
    sget-object v0, Landroidx/versionedparcelable/f;->C:Ljava/nio/charset/Charset;

    .line 5
    invoke-virtual {p1, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 8
    move-result-object p1

    .line 9
    iget-object v0, p0, Landroidx/versionedparcelable/f;->w:Ljava/io/DataOutputStream;

    .line 11
    array-length v1, p1

    .line 12
    invoke-virtual {v0, v1}, Ljava/io/DataOutputStream;->writeInt(I)V

    .line 15
    iget-object v0, p0, Landroidx/versionedparcelable/f;->w:Ljava/io/DataOutputStream;

    .line 17
    invoke-virtual {v0, p1}, Ljava/io/OutputStream;->write([B)V

    .line 20
    return-void

    .line 21
    :catch_0
    move-exception p1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object p1, p0, Landroidx/versionedparcelable/f;->w:Ljava/io/DataOutputStream;

    .line 25
    const/4 v0, -0x1

    .line 26
    invoke-virtual {p1, v0}, Ljava/io/DataOutputStream;->writeInt(I)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    return-void

    .line 30
    :goto_0
    new-instance v0, Landroidx/versionedparcelable/VersionedParcel$ParcelException;

    .line 32
    invoke-direct {v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 35
    throw v0
.end method

.method public g1(Landroid/os/IBinder;)V
    .locals 1

    .prologue
    .line 1
    iget-boolean p1, p0, Landroidx/versionedparcelable/f;->y:Z

    .line 3
    if-eqz p1, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    .line 8
    const-string v0, "Binders cannot be written to an OutputStream"

    .line 10
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 13
    throw p1
.end method

.method public i0(I)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/versionedparcelable/f;->a()V

    .line 4
    new-instance v0, Landroidx/versionedparcelable/f$b;

    .line 6
    iget-object v1, p0, Landroidx/versionedparcelable/f;->u:Ljava/io/DataOutputStream;

    .line 8
    invoke-direct {v0, p1, v1}, Landroidx/versionedparcelable/f$b;-><init>(ILjava/io/DataOutputStream;)V

    .line 11
    iput-object v0, p0, Landroidx/versionedparcelable/f;->x:Landroidx/versionedparcelable/f$b;

    .line 13
    iget-object p1, v0, Landroidx/versionedparcelable/f$b;->b:Ljava/io/DataOutputStream;

    .line 15
    iput-object p1, p0, Landroidx/versionedparcelable/f;->w:Ljava/io/DataOutputStream;

    .line 17
    return-void
.end method

.method public i1(Landroid/os/IInterface;)V
    .locals 1

    .prologue
    .line 1
    iget-boolean p1, p0, Landroidx/versionedparcelable/f;->y:Z

    .line 3
    if-eqz p1, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    .line 8
    const-string v0, "Binders cannot be written to an OutputStream"

    .line 10
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 13
    throw p1
.end method

.method public j0(ZZ)V
    .locals 0

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iput-boolean p2, p0, Landroidx/versionedparcelable/f;->y:Z

    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    .line 8
    const-string p2, "Serialization of this object is not allowed"

    .line 10
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 13
    throw p1
.end method

.method public l()Z
    .locals 2

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Landroidx/versionedparcelable/f;->v:Ljava/io/DataInputStream;

    .line 3
    invoke-virtual {v0}, Ljava/io/DataInputStream;->readBoolean()Z

    .line 6
    move-result v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    return v0

    .line 8
    :catch_0
    move-exception v0

    .line 9
    new-instance v1, Landroidx/versionedparcelable/VersionedParcel$ParcelException;

    .line 11
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 14
    throw v1
.end method

.method public m0(Z)V
    .locals 1

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Landroidx/versionedparcelable/f;->w:Ljava/io/DataOutputStream;

    .line 3
    invoke-virtual {v0, p1}, Ljava/io/DataOutputStream;->writeBoolean(Z)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    return-void

    .line 7
    :catch_0
    move-exception p1

    .line 8
    new-instance v0, Landroidx/versionedparcelable/VersionedParcel$ParcelException;

    .line 10
    invoke-direct {v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 13
    throw v0
.end method

.method public p()Landroid/os/Bundle;
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/versionedparcelable/f;->L()I

    .line 4
    move-result v0

    .line 5
    if-gez v0, :cond_0

    .line 7
    const/4 v0, 0x0

    .line 8
    return-object v0

    .line 9
    :cond_0
    new-instance v1, Landroid/os/Bundle;

    .line 11
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 14
    const/4 v2, 0x0

    .line 15
    :goto_0
    if-ge v2, v0, :cond_1

    .line 17
    invoke-virtual {p0}, Landroidx/versionedparcelable/f;->c0()Ljava/lang/String;

    .line 20
    move-result-object v3

    .line 21
    invoke-virtual {p0}, Landroidx/versionedparcelable/f;->L()I

    .line 24
    move-result v4

    .line 25
    invoke-direct {p0, v4, v3, v1}, Landroidx/versionedparcelable/f;->o1(ILjava/lang/String;Landroid/os/Bundle;)V

    .line 28
    add-int/lit8 v2, v2, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    return-object v1
.end method

.method public q0(Landroid/os/Bundle;)V
    .locals 3

    .prologue
    .line 1
    if-eqz p1, :cond_1

    .line 3
    :try_start_0
    invoke-virtual {p1}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Landroidx/versionedparcelable/f;->w:Ljava/io/DataOutputStream;

    .line 9
    invoke-interface {v0}, Ljava/util/Set;->size()I

    .line 12
    move-result v2

    .line 13
    invoke-virtual {v1, v2}, Ljava/io/DataOutputStream;->writeInt(I)V

    .line 16
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 19
    move-result-object v0

    .line 20
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 26
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Ljava/lang/String;

    .line 32
    invoke-virtual {p0, v1}, Landroidx/versionedparcelable/f;->e1(Ljava/lang/String;)V

    .line 35
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 38
    move-result-object v1

    .line 39
    invoke-direct {p0, v1}, Landroidx/versionedparcelable/f;->p1(Ljava/lang/Object;)V

    .line 42
    goto :goto_0

    .line 43
    :catch_0
    move-exception p1

    .line 44
    goto :goto_1

    .line 45
    :cond_0
    return-void

    .line 46
    :cond_1
    iget-object p1, p0, Landroidx/versionedparcelable/f;->w:Ljava/io/DataOutputStream;

    .line 48
    const/4 v0, -0x1

    .line 49
    invoke-virtual {p1, v0}, Ljava/io/DataOutputStream;->writeInt(I)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 52
    return-void

    .line 53
    :goto_1
    new-instance v0, Landroidx/versionedparcelable/VersionedParcel$ParcelException;

    .line 55
    invoke-direct {v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 58
    throw v0
.end method

.method public s()[B
    .locals 2

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Landroidx/versionedparcelable/f;->v:Ljava/io/DataInputStream;

    .line 3
    invoke-virtual {v0}, Ljava/io/DataInputStream;->readInt()I

    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 9
    new-array v0, v0, [B

    .line 11
    iget-object v1, p0, Landroidx/versionedparcelable/f;->v:Ljava/io/DataInputStream;

    .line 13
    invoke-virtual {v1, v0}, Ljava/io/DataInputStream;->readFully([B)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    return-object v0

    .line 17
    :catch_0
    move-exception v0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    return-object v0

    .line 21
    :goto_0
    new-instance v1, Landroidx/versionedparcelable/VersionedParcel$ParcelException;

    .line 23
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 26
    throw v1
.end method

.method public t0([B)V
    .locals 2

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    :try_start_0
    iget-object v0, p0, Landroidx/versionedparcelable/f;->w:Ljava/io/DataOutputStream;

    .line 5
    array-length v1, p1

    .line 6
    invoke-virtual {v0, v1}, Ljava/io/DataOutputStream;->writeInt(I)V

    .line 9
    iget-object v0, p0, Landroidx/versionedparcelable/f;->w:Ljava/io/DataOutputStream;

    .line 11
    invoke-virtual {v0, p1}, Ljava/io/OutputStream;->write([B)V

    .line 14
    return-void

    .line 15
    :catch_0
    move-exception p1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object p1, p0, Landroidx/versionedparcelable/f;->w:Ljava/io/DataOutputStream;

    .line 19
    const/4 v0, -0x1

    .line 20
    invoke-virtual {p1, v0}, Ljava/io/DataOutputStream;->writeInt(I)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    return-void

    .line 24
    :goto_0
    new-instance v0, Landroidx/versionedparcelable/VersionedParcel$ParcelException;

    .line 26
    invoke-direct {v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 29
    throw v0
.end method

.method protected v()Ljava/lang/CharSequence;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public v0([BII)V
    .locals 1

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    :try_start_0
    iget-object v0, p0, Landroidx/versionedparcelable/f;->w:Ljava/io/DataOutputStream;

    .line 5
    invoke-virtual {v0, p3}, Ljava/io/DataOutputStream;->writeInt(I)V

    .line 8
    iget-object v0, p0, Landroidx/versionedparcelable/f;->w:Ljava/io/DataOutputStream;

    .line 10
    invoke-virtual {v0, p1, p2, p3}, Ljava/io/DataOutputStream;->write([BII)V

    .line 13
    return-void

    .line 14
    :catch_0
    move-exception p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object p1, p0, Landroidx/versionedparcelable/f;->w:Ljava/io/DataOutputStream;

    .line 18
    const/4 p2, -0x1

    .line 19
    invoke-virtual {p1, p2}, Ljava/io/DataOutputStream;->writeInt(I)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    return-void

    .line 23
    :goto_0
    new-instance p2, Landroidx/versionedparcelable/VersionedParcel$ParcelException;

    .line 25
    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 28
    throw p2
.end method

.method public y()D
    .locals 2

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Landroidx/versionedparcelable/f;->v:Ljava/io/DataInputStream;

    .line 3
    invoke-virtual {v0}, Ljava/io/DataInputStream;->readDouble()D

    .line 6
    move-result-wide v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    return-wide v0

    .line 8
    :catch_0
    move-exception v0

    .line 9
    new-instance v1, Landroidx/versionedparcelable/VersionedParcel$ParcelException;

    .line 11
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 14
    throw v1
.end method

.method protected y0(Ljava/lang/CharSequence;)V
    .locals 1

    .prologue
    .line 1
    iget-boolean p1, p0, Landroidx/versionedparcelable/f;->y:Z

    .line 3
    if-eqz p1, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    .line 8
    const-string v0, "CharSequence cannot be written to an OutputStream"

    .line 10
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 13
    throw p1
.end method
