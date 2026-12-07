.class final Landroidx/media3/common/util/v$b;
.super Ljava/lang/Object;
.source "GlProgram.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/common/util/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "b"
.end annotation


# instance fields
.field public final a:Ljava/lang/String;

.field private final b:I

.field private final c:I

.field private final d:[F

.field private final e:[I

.field private f:I

.field private g:I

.field private h:I


# direct methods
.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/common/util/v$b;->a:Ljava/lang/String;

    .line 6
    iput p2, p0, Landroidx/media3/common/util/v$b;->b:I

    .line 8
    iput p3, p0, Landroidx/media3/common/util/v$b;->c:I

    .line 10
    const/16 p1, 0x10

    .line 12
    new-array p1, p1, [F

    .line 14
    iput-object p1, p0, Landroidx/media3/common/util/v$b;->d:[F

    .line 16
    const/4 p1, 0x4

    .line 17
    new-array p1, p1, [I

    .line 19
    iput-object p1, p0, Landroidx/media3/common/util/v$b;->e:[I

    .line 21
    const/16 p1, 0x2601

    .line 23
    iput p1, p0, Landroidx/media3/common/util/v$b;->h:I

    .line 25
    return-void
.end method

.method public static b(II)Landroidx/media3/common/util/v$b;
    .locals 12

    .prologue
    .line 1
    const/4 v1, 0x1

    .line 2
    new-array v2, v1, [I

    .line 4
    const v3, 0x8b87

    .line 7
    const/4 v11, 0x0

    .line 8
    invoke-static {p0, v3, v2, v11}, Landroid/opengl/GLES20;->glGetProgramiv(II[II)V

    .line 11
    new-array v7, v1, [I

    .line 13
    aget v2, v2, v11

    .line 15
    new-array v9, v2, [B

    .line 17
    new-array v3, v1, [I

    .line 19
    new-array v5, v1, [I

    .line 21
    const/4 v8, 0x0

    .line 22
    const/4 v10, 0x0

    .line 23
    const/4 v4, 0x0

    .line 24
    const/4 v6, 0x0

    .line 25
    move v0, p0

    .line 26
    move v1, p1

    .line 27
    invoke-static/range {v0 .. v10}, Landroid/opengl/GLES20;->glGetActiveUniform(III[II[II[II[BI)V

    .line 30
    new-instance v1, Ljava/lang/String;

    .line 32
    invoke-static {v9}, Landroidx/media3/common/util/v;->a([B)I

    .line 35
    move-result v2

    .line 36
    invoke-direct {v1, v9, v11, v2}, Ljava/lang/String;-><init>([BII)V

    .line 39
    invoke-static {p0, v1}, Landroid/opengl/GLES20;->glGetUniformLocation(ILjava/lang/String;)I

    .line 42
    move-result v0

    .line 43
    new-instance v2, Landroidx/media3/common/util/v$b;

    .line 45
    aget v3, v7, v11

    .line 47
    invoke-direct {v2, v1, v0, v3}, Landroidx/media3/common/util/v$b;-><init>(Ljava/lang/String;II)V

    .line 50
    return-object v2
.end method


# virtual methods
.method public a(Z)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/util/GlUtil$GlException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/common/util/v$b;->c:I

    .line 3
    const/16 v1, 0x1404

    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    if-eq v0, v1, :cond_8

    .line 9
    const/16 v1, 0x1406

    .line 11
    if-eq v0, v1, :cond_7

    .line 13
    const v1, 0x8b5e    # 4.9996E-41f

    .line 16
    if-eq v0, v1, :cond_0

    .line 18
    const v4, 0x8be7

    .line 21
    if-eq v0, v4, :cond_0

    .line 23
    const v4, 0x8d66

    .line 26
    if-eq v0, v4, :cond_0

    .line 28
    packed-switch v0, :pswitch_data_0

    .line 31
    packed-switch v0, :pswitch_data_1

    .line 34
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 36
    new-instance v0, Ljava/lang/StringBuilder;

    .line 38
    const-string v1, "Unexpected uniform type: "

    .line 40
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 43
    iget v1, p0, Landroidx/media3/common/util/v$b;->c:I

    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 48
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    move-result-object v0

    .line 52
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    throw p1

    .line 56
    :pswitch_0
    iget p1, p0, Landroidx/media3/common/util/v$b;->b:I

    .line 58
    iget-object v0, p0, Landroidx/media3/common/util/v$b;->d:[F

    .line 60
    invoke-static {p1, v2, v3, v0, v3}, Landroid/opengl/GLES20;->glUniformMatrix4fv(IIZ[FI)V

    .line 63
    invoke-static {}, Landroidx/media3/common/util/GlUtil;->f()V

    .line 66
    return-void

    .line 67
    :pswitch_1
    iget p1, p0, Landroidx/media3/common/util/v$b;->b:I

    .line 69
    iget-object v0, p0, Landroidx/media3/common/util/v$b;->d:[F

    .line 71
    invoke-static {p1, v2, v3, v0, v3}, Landroid/opengl/GLES20;->glUniformMatrix3fv(IIZ[FI)V

    .line 74
    invoke-static {}, Landroidx/media3/common/util/GlUtil;->f()V

    .line 77
    return-void

    .line 78
    :pswitch_2
    iget p1, p0, Landroidx/media3/common/util/v$b;->b:I

    .line 80
    iget-object v0, p0, Landroidx/media3/common/util/v$b;->e:[I

    .line 82
    invoke-static {p1, v2, v0, v3}, Landroid/opengl/GLES20;->glUniform4iv(II[II)V

    .line 85
    invoke-static {}, Landroidx/media3/common/util/GlUtil;->f()V

    .line 88
    return-void

    .line 89
    :pswitch_3
    iget p1, p0, Landroidx/media3/common/util/v$b;->b:I

    .line 91
    iget-object v0, p0, Landroidx/media3/common/util/v$b;->e:[I

    .line 93
    invoke-static {p1, v2, v0, v3}, Landroid/opengl/GLES20;->glUniform3iv(II[II)V

    .line 96
    invoke-static {}, Landroidx/media3/common/util/GlUtil;->f()V

    .line 99
    return-void

    .line 100
    :pswitch_4
    iget p1, p0, Landroidx/media3/common/util/v$b;->b:I

    .line 102
    iget-object v0, p0, Landroidx/media3/common/util/v$b;->e:[I

    .line 104
    invoke-static {p1, v2, v0, v3}, Landroid/opengl/GLES20;->glUniform2iv(II[II)V

    .line 107
    invoke-static {}, Landroidx/media3/common/util/GlUtil;->f()V

    .line 110
    return-void

    .line 111
    :pswitch_5
    iget p1, p0, Landroidx/media3/common/util/v$b;->b:I

    .line 113
    iget-object v0, p0, Landroidx/media3/common/util/v$b;->d:[F

    .line 115
    invoke-static {p1, v2, v0, v3}, Landroid/opengl/GLES20;->glUniform4fv(II[FI)V

    .line 118
    invoke-static {}, Landroidx/media3/common/util/GlUtil;->f()V

    .line 121
    return-void

    .line 122
    :pswitch_6
    iget p1, p0, Landroidx/media3/common/util/v$b;->b:I

    .line 124
    iget-object v0, p0, Landroidx/media3/common/util/v$b;->d:[F

    .line 126
    invoke-static {p1, v2, v0, v3}, Landroid/opengl/GLES20;->glUniform3fv(II[FI)V

    .line 129
    invoke-static {}, Landroidx/media3/common/util/GlUtil;->f()V

    .line 132
    return-void

    .line 133
    :pswitch_7
    iget p1, p0, Landroidx/media3/common/util/v$b;->b:I

    .line 135
    iget-object v0, p0, Landroidx/media3/common/util/v$b;->d:[F

    .line 137
    invoke-static {p1, v2, v0, v3}, Landroid/opengl/GLES20;->glUniform2fv(II[FI)V

    .line 140
    invoke-static {}, Landroidx/media3/common/util/GlUtil;->f()V

    .line 143
    return-void

    .line 144
    :cond_0
    iget v0, p0, Landroidx/media3/common/util/v$b;->f:I

    .line 146
    if-eqz v0, :cond_6

    .line 148
    const v0, 0x84c0

    .line 151
    iget v2, p0, Landroidx/media3/common/util/v$b;->g:I

    .line 153
    add-int/2addr v2, v0

    .line 154
    invoke-static {v2}, Landroid/opengl/GLES20;->glActiveTexture(I)V

    .line 157
    invoke-static {}, Landroidx/media3/common/util/GlUtil;->f()V

    .line 160
    iget v0, p0, Landroidx/media3/common/util/v$b;->c:I

    .line 162
    const/16 v2, 0xde1

    .line 164
    if-ne v0, v1, :cond_1

    .line 166
    move v3, v2

    .line 167
    goto :goto_0

    .line 168
    :cond_1
    const v3, 0x8d65

    .line 171
    :goto_0
    iget v4, p0, Landroidx/media3/common/util/v$b;->f:I

    .line 173
    if-eq v0, v1, :cond_3

    .line 175
    if-nez p1, :cond_2

    .line 177
    goto :goto_1

    .line 178
    :cond_2
    const/16 p1, 0x2600

    .line 180
    goto :goto_2

    .line 181
    :cond_3
    :goto_1
    const/16 p1, 0x2601

    .line 183
    :goto_2
    invoke-static {v3, v4, p1}, Landroidx/media3/common/util/GlUtil;->c(III)V

    .line 186
    iget p1, p0, Landroidx/media3/common/util/v$b;->c:I

    .line 188
    if-ne p1, v1, :cond_5

    .line 190
    iget p1, p0, Landroidx/media3/common/util/v$b;->h:I

    .line 192
    const/16 v0, 0x2703

    .line 194
    if-ne p1, v0, :cond_4

    .line 196
    invoke-static {v2}, Landroid/opengl/GLES20;->glGenerateMipmap(I)V

    .line 199
    invoke-static {}, Landroidx/media3/common/util/GlUtil;->f()V

    .line 202
    :cond_4
    const/16 p1, 0x2801

    .line 204
    iget v0, p0, Landroidx/media3/common/util/v$b;->h:I

    .line 206
    invoke-static {v2, p1, v0}, Landroid/opengl/GLES20;->glTexParameteri(III)V

    .line 209
    invoke-static {}, Landroidx/media3/common/util/GlUtil;->f()V

    .line 212
    :cond_5
    iget p1, p0, Landroidx/media3/common/util/v$b;->b:I

    .line 214
    iget v0, p0, Landroidx/media3/common/util/v$b;->g:I

    .line 216
    invoke-static {p1, v0}, Landroid/opengl/GLES20;->glUniform1i(II)V

    .line 219
    invoke-static {}, Landroidx/media3/common/util/GlUtil;->f()V

    .line 222
    return-void

    .line 223
    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 225
    const-string v0, "No call to setSamplerTexId() before bind."

    .line 227
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 230
    throw p1

    .line 231
    :cond_7
    iget p1, p0, Landroidx/media3/common/util/v$b;->b:I

    .line 233
    iget-object v0, p0, Landroidx/media3/common/util/v$b;->d:[F

    .line 235
    invoke-static {p1, v2, v0, v3}, Landroid/opengl/GLES20;->glUniform1fv(II[FI)V

    .line 238
    invoke-static {}, Landroidx/media3/common/util/GlUtil;->f()V

    .line 241
    return-void

    .line 242
    :cond_8
    iget p1, p0, Landroidx/media3/common/util/v$b;->b:I

    .line 244
    iget-object v0, p0, Landroidx/media3/common/util/v$b;->e:[I

    .line 246
    invoke-static {p1, v2, v0, v3}, Landroid/opengl/GLES20;->glUniform1iv(II[II)V

    .line 249
    invoke-static {}, Landroidx/media3/common/util/GlUtil;->f()V

    .line 252
    return-void

    .line 28
    :pswitch_data_0
    .packed-switch 0x8b50
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
    .end packed-switch

    .line 31
    :pswitch_data_1
    .packed-switch 0x8b5b
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public c(F)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/util/v$b;->d:[F

    .line 3
    const/4 v1, 0x0

    .line 4
    aput p1, v0, v1

    .line 6
    return-void
.end method

.method public d([F)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/util/v$b;->d:[F

    .line 3
    array-length v1, p1

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-static {p1, v2, v0, v2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 8
    return-void
.end method

.method public e(I)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/util/v$b;->e:[I

    .line 3
    const/4 v1, 0x0

    .line 4
    aput p1, v0, v1

    .line 6
    return-void
.end method

.method public f([I)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/util/v$b;->e:[I

    .line 3
    array-length v1, p1

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-static {p1, v2, v0, v2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 8
    return-void
.end method

.method public g(II)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/util/v$b;->f:I

    .line 3
    iput p2, p0, Landroidx/media3/common/util/v$b;->g:I

    .line 5
    return-void
.end method

.method public h(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/util/v$b;->h:I

    .line 3
    return-void
.end method
