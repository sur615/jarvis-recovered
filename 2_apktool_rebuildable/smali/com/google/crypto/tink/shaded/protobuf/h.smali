.class public final Lcom/google/crypto/tink/shaded/protobuf/h;
.super Lcom/google/crypto/tink/shaded/protobuf/i;
.source "SourceFile"


# instance fields
.field public final f:I

.field public final g:I


# direct methods
.method public constructor <init>(II[B)V
    .locals 1

    invoke-direct {p0, p3}, Lcom/google/crypto/tink/shaded/protobuf/i;-><init>([B)V

    add-int v0, p1, p2

    array-length p3, p3

    invoke-static {p1, v0, p3}, Lcom/google/crypto/tink/shaded/protobuf/j;->g(III)I

    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/h;->f:I

    iput p2, p0, Lcom/google/crypto/tink/shaded/protobuf/h;->g:I

    return-void
.end method


# virtual methods
.method public final f(I)B
    .locals 4

    add-int/lit8 v0, p1, 0x1

    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/h;->g:I

    sub-int v0, v1, v0

    or-int/2addr v0, p1

    if-gez v0, :cond_1

    if-gez p1, :cond_0

    new-instance v0, Ljava/lang/ArrayIndexOutOfBoundsException;

    const-string v1, "Index < 0: "

    invoke-static {p1, v1}, LC1/a;->j(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_0
    new-instance v0, Ljava/lang/ArrayIndexOutOfBoundsException;

    const-string v2, "Index > length: "

    const-string v3, ", "

    invoke-static {p1, v1, v2, v3}, LC1/a;->i(IILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/h;->f:I

    add-int/2addr v0, p1

    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/i;->e:[B

    aget-byte p1, p1, v0

    return p1
.end method

.method public final i(I[B)V
    .locals 3

    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/h;->f:I

    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/i;->e:[B

    const/4 v2, 0x0

    invoke-static {v1, v0, p2, v2, p1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    return-void
.end method

.method public final k()I
    .locals 1

    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/h;->f:I

    return v0
.end method

.method public final l(I)B
    .locals 1

    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/h;->f:I

    add-int/2addr v0, p1

    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/i;->e:[B

    aget-byte p1, p1, v0

    return p1
.end method

.method public final size()I
    .locals 1

    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/h;->g:I

    return v0
.end method
