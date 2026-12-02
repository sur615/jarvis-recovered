.class public final synthetic LD2/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LX0/A;
.implements Lt0/k;


# instance fields
.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LD2/a;->f:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lt0/j;Lt0/l;)V
    .locals 1

    iget v0, p0, LD2/a;->f:I

    packed-switch v0, :pswitch_data_0

    invoke-interface {p1}, Lt0/j;->e()V

    return-void

    :pswitch_0
    invoke-interface {p1}, Lt0/j;->d()V

    return-void

    :pswitch_1
    invoke-interface {p1, p2}, Lt0/j;->c(Lt0/l;)V

    return-void

    :pswitch_2
    invoke-interface {p1, p2}, Lt0/j;->a(Lt0/l;)V

    return-void

    :pswitch_3
    invoke-interface {p1, p2}, Lt0/j;->b(Lt0/l;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0xd
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public b(Lh1/o;)La1/b;
    .locals 9

    iget v0, p0, LD2/a;->f:I

    packed-switch v0, :pswitch_data_0

    :pswitch_0
    sget-object v0, La1/o;->a:La1/o;

    const-string v1, "type.googleapis.com/google.crypto.tink.HmacKey"

    iget-object v2, p1, Lh1/o;->a:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    :try_start_0
    iget-object v1, p1, Lh1/o;->c:Ljava/lang/Object;

    check-cast v1, Lcom/google/crypto/tink/shaded/protobuf/j;

    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/r;->a()Lcom/google/crypto/tink/shaded/protobuf/r;

    move-result-object v2

    invoke-static {v1, v2}, Lm1/Q;->G(Lcom/google/crypto/tink/shaded/protobuf/j;Lcom/google/crypto/tink/shaded/protobuf/r;)Lm1/Q;

    move-result-object v1

    invoke-virtual {v1}, Lm1/Q;->E()I

    move-result v2

    if-nez v2, :cond_0

    new-instance v2, LB/j;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    const/4 v3, 0x0

    iput-object v3, v2, LB/j;->b:Ljava/lang/Object;

    iput-object v3, v2, LB/j;->c:Ljava/lang/Object;

    iput-object v3, v2, LB/j;->d:Ljava/lang/Object;

    sget-object v4, Li1/d;->o:Li1/d;

    iput-object v4, v2, LB/j;->e:Ljava/lang/Object;

    invoke-virtual {v1}, Lm1/Q;->C()Lcom/google/crypto/tink/shaded/protobuf/j;

    move-result-object v4

    invoke-virtual {v4}, Lcom/google/crypto/tink/shaded/protobuf/j;->size()I

    move-result v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    iput-object v4, v2, LB/j;->b:Ljava/lang/Object;

    invoke-virtual {v1}, Lm1/Q;->D()Lm1/V;

    move-result-object v4

    invoke-virtual {v4}, Lm1/V;->C()I

    move-result v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    iput-object v4, v2, LB/j;->c:Ljava/lang/Object;

    invoke-virtual {v1}, Lm1/Q;->D()Lm1/V;

    move-result-object v4

    invoke-virtual {v4}, Lm1/V;->B()Lm1/O;

    move-result-object v4

    invoke-static {v4}, Li1/l;->a(Lm1/O;)Li1/d;

    move-result-object v4

    iput-object v4, v2, LB/j;->d:Ljava/lang/Object;

    iget-object v4, p1, Lh1/o;->e:Ljava/lang/Object;

    check-cast v4, Lm1/r0;

    invoke-static {v4}, Li1/l;->b(Lm1/r0;)Li1/d;

    move-result-object v4

    iput-object v4, v2, LB/j;->e:Ljava/lang/Object;

    invoke-virtual {v2}, LB/j;->d()Li1/k;

    move-result-object v2

    new-instance v4, LG1/h;

    const/16 v5, 0xe

    invoke-direct {v4, v5}, LG1/h;-><init>(I)V

    iput-object v3, v4, LG1/h;->c:Ljava/lang/Object;

    iput-object v3, v4, LG1/h;->d:Ljava/lang/Object;

    iput-object v2, v4, LG1/h;->b:Ljava/lang/Object;

    invoke-virtual {v1}, Lm1/Q;->C()Lcom/google/crypto/tink/shaded/protobuf/j;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/j;->j()[B

    move-result-object v1

    invoke-static {v1, v0}, Ll0/d;->o([BLa1/o;)Ll0/d;

    move-result-object v0

    iput-object v0, v4, LG1/h;->c:Ljava/lang/Object;

    iget-object p1, p1, Lh1/o;->f:Ljava/lang/Object;

    check-cast p1, Ljava/lang/Integer;

    iput-object p1, v4, LG1/h;->d:Ljava/lang/Object;

    invoke-virtual {v4}, LG1/h;->h()Li1/j;

    move-result-object p1

    return-object p1

    :cond_0
    new-instance p1, Ljava/security/GeneralSecurityException;

    const-string v0, "Only version 0 keys are accepted"

    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_0
    .catch Lcom/google/crypto/tink/shaded/protobuf/F; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    new-instance p1, Ljava/security/GeneralSecurityException;

    const-string v0, "Parsing HmacKey failed"

    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Wrong type URL in call to HmacProtoSerialization.parseKey"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_1
    sget-object v0, La1/o;->a:La1/o;

    const-string v1, "type.googleapis.com/google.crypto.tink.AesCmacKey"

    iget-object v2, p1, Lh1/o;->a:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    :try_start_1
    iget-object v1, p1, Lh1/o;->c:Ljava/lang/Object;

    check-cast v1, Lcom/google/crypto/tink/shaded/protobuf/j;

    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/r;->a()Lcom/google/crypto/tink/shaded/protobuf/r;

    move-result-object v2

    invoke-static {v1, v2}, Lm1/b;->F(Lcom/google/crypto/tink/shaded/protobuf/j;Lcom/google/crypto/tink/shaded/protobuf/r;)Lm1/b;

    move-result-object v1

    invoke-virtual {v1}, Lm1/b;->D()I

    move-result v2

    if-nez v2, :cond_3

    new-instance v2, LG1/h;

    const/16 v3, 0xd

    invoke-direct {v2, v3}, LG1/h;-><init>(I)V

    const/4 v3, 0x0

    iput-object v3, v2, LG1/h;->b:Ljava/lang/Object;

    iput-object v3, v2, LG1/h;->c:Ljava/lang/Object;

    sget-object v4, Li1/d;->f:Li1/d;

    iput-object v4, v2, LG1/h;->d:Ljava/lang/Object;

    invoke-virtual {v1}, Lm1/b;->B()Lcom/google/crypto/tink/shaded/protobuf/j;

    move-result-object v4

    invoke-virtual {v4}, Lcom/google/crypto/tink/shaded/protobuf/j;->size()I

    move-result v4

    invoke-virtual {v2, v4}, LG1/h;->y(I)V

    invoke-virtual {v1}, Lm1/b;->C()Lm1/f;

    move-result-object v4

    invoke-virtual {v4}, Lm1/f;->A()I

    move-result v4

    const/16 v5, 0xa

    if-lt v4, v5, :cond_2

    const/16 v5, 0x10

    if-lt v5, v4, :cond_2

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    iput-object v4, v2, LG1/h;->c:Ljava/lang/Object;

    iget-object v4, p1, Lh1/o;->e:Ljava/lang/Object;

    check-cast v4, Lm1/r0;

    invoke-static {v4}, Li1/f;->a(Lm1/r0;)Li1/d;

    move-result-object v4

    iput-object v4, v2, LG1/h;->d:Ljava/lang/Object;

    invoke-virtual {v2}, LG1/h;->g()Li1/e;

    move-result-object v2

    new-instance v4, LG1/h;

    const/16 v5, 0xc

    invoke-direct {v4, v5}, LG1/h;-><init>(I)V

    iput-object v3, v4, LG1/h;->c:Ljava/lang/Object;

    iput-object v3, v4, LG1/h;->d:Ljava/lang/Object;

    iput-object v2, v4, LG1/h;->b:Ljava/lang/Object;

    invoke-virtual {v1}, Lm1/b;->B()Lcom/google/crypto/tink/shaded/protobuf/j;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/j;->j()[B

    move-result-object v1

    invoke-static {v1, v0}, Ll0/d;->o([BLa1/o;)Ll0/d;

    move-result-object v0

    iput-object v0, v4, LG1/h;->c:Ljava/lang/Object;

    iget-object p1, p1, Lh1/o;->f:Ljava/lang/Object;

    check-cast p1, Ljava/lang/Integer;

    iput-object p1, v4, LG1/h;->d:Ljava/lang/Object;

    invoke-virtual {v4}, LG1/h;->f()Li1/a;

    move-result-object p1

    return-object p1

    :cond_2
    new-instance p1, Ljava/security/GeneralSecurityException;

    const-string v0, "Invalid tag size for AesCmacParameters: "

    invoke-static {v4, v0}, LC1/a;->j(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    new-instance p1, Ljava/security/GeneralSecurityException;

    const-string v0, "Only version 0 keys are accepted"

    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_1
    .catch Lcom/google/crypto/tink/shaded/protobuf/F; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    new-instance p1, Ljava/security/GeneralSecurityException;

    const-string v0, "Parsing AesCmacKey failed"

    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Wrong type URL in call to AesCmacParameters.parseParameters"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_2
    sget-object v0, La1/o;->a:La1/o;

    const-string v1, "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key"

    iget-object v2, p1, Lh1/o;->a:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_a

    :try_start_2
    iget-object v1, p1, Lh1/o;->c:Ljava/lang/Object;

    check-cast v1, Lcom/google/crypto/tink/shaded/protobuf/j;

    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/r;->a()Lcom/google/crypto/tink/shaded/protobuf/r;

    move-result-object v2

    invoke-static {v1, v2}, Lm1/u0;->D(Lcom/google/crypto/tink/shaded/protobuf/j;Lcom/google/crypto/tink/shaded/protobuf/r;)Lm1/u0;

    move-result-object v1

    invoke-virtual {v1}, Lm1/u0;->B()I

    move-result v2

    if-nez v2, :cond_9

    iget-object v2, p1, Lh1/o;->e:Ljava/lang/Object;

    check-cast v2, Lm1/r0;

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    const/4 v4, 0x1

    if-eq v3, v4, :cond_8

    const/4 v4, 0x2

    if-eq v3, v4, :cond_7

    const/4 v4, 0x3

    if-eq v3, v4, :cond_6

    const/4 v4, 0x4

    if-ne v3, v4, :cond_5

    goto :goto_0

    :cond_5
    new-instance p1, Ljava/security/GeneralSecurityException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Unable to parse OutputPrefixType: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2}, Lm1/r0;->b()I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_6
    sget-object v2, Lb1/j;->q:Lb1/j;

    goto :goto_1

    :cond_7
    :goto_0
    sget-object v2, Lb1/j;->p:Lb1/j;

    goto :goto_1

    :cond_8
    sget-object v2, Lb1/j;->o:Lb1/j;

    :goto_1
    invoke-virtual {v1}, Lm1/u0;->A()Lcom/google/crypto/tink/shaded/protobuf/j;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/j;->j()[B

    move-result-object v1

    invoke-static {v1, v0}, Ll0/d;->o([BLa1/o;)Ll0/d;

    move-result-object v0

    iget-object p1, p1, Lh1/o;->f:Ljava/lang/Object;

    check-cast p1, Ljava/lang/Integer;

    invoke-static {v2, v0, p1}, Lb1/w;->b(Lb1/j;Ll0/d;Ljava/lang/Integer;)Lb1/w;

    move-result-object p1

    return-object p1

    :cond_9
    new-instance p1, Ljava/security/GeneralSecurityException;

    const-string v0, "Only version 0 keys are accepted"

    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_2
    .catch Lcom/google/crypto/tink/shaded/protobuf/F; {:try_start_2 .. :try_end_2} :catch_2

    :catch_2
    new-instance p1, Ljava/security/GeneralSecurityException;

    const-string v0, "Parsing XChaCha20Poly1305Key failed"

    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_a
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Wrong type URL in call to XChaCha20Poly1305Parameters.parseParameters"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_3
    sget-object v0, La1/o;->a:La1/o;

    const-string v1, "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key"

    iget-object v2, p1, Lh1/o;->a:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_10

    :try_start_3
    iget-object v1, p1, Lh1/o;->c:Ljava/lang/Object;

    check-cast v1, Lcom/google/crypto/tink/shaded/protobuf/j;

    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/r;->a()Lcom/google/crypto/tink/shaded/protobuf/r;

    move-result-object v2

    invoke-static {v1, v2}, Lm1/J;->D(Lcom/google/crypto/tink/shaded/protobuf/j;Lcom/google/crypto/tink/shaded/protobuf/r;)Lm1/J;

    move-result-object v1

    invoke-virtual {v1}, Lm1/J;->B()I

    move-result v2

    if-nez v2, :cond_f

    iget-object v2, p1, Lh1/o;->e:Ljava/lang/Object;

    check-cast v2, Lm1/r0;

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    const/4 v4, 0x1

    if-eq v3, v4, :cond_e

    const/4 v4, 0x2

    if-eq v3, v4, :cond_d

    const/4 v4, 0x3

    if-eq v3, v4, :cond_c

    const/4 v4, 0x4

    if-ne v3, v4, :cond_b

    goto :goto_2

    :cond_b
    new-instance p1, Ljava/security/GeneralSecurityException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Unable to parse OutputPrefixType: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2}, Lm1/r0;->b()I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_c
    sget-object v2, Lb1/j;->n:Lb1/j;

    goto :goto_3

    :cond_d
    :goto_2
    sget-object v2, Lb1/j;->m:Lb1/j;

    goto :goto_3

    :cond_e
    sget-object v2, Lb1/j;->l:Lb1/j;

    :goto_3
    invoke-virtual {v1}, Lm1/J;->A()Lcom/google/crypto/tink/shaded/protobuf/j;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/j;->j()[B

    move-result-object v1

    invoke-static {v1, v0}, Ll0/d;->o([BLa1/o;)Ll0/d;

    move-result-object v0

    iget-object p1, p1, Lh1/o;->f:Ljava/lang/Object;

    check-cast p1, Ljava/lang/Integer;

    invoke-static {v2, v0, p1}, Lb1/s;->b(Lb1/j;Ll0/d;Ljava/lang/Integer;)Lb1/s;

    move-result-object p1

    return-object p1

    :cond_f
    new-instance p1, Ljava/security/GeneralSecurityException;

    const-string v0, "Only version 0 keys are accepted"

    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_3
    .catch Lcom/google/crypto/tink/shaded/protobuf/F; {:try_start_3 .. :try_end_3} :catch_3

    :catch_3
    new-instance p1, Ljava/security/GeneralSecurityException;

    const-string v0, "Parsing ChaCha20Poly1305Key failed"

    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_10
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Wrong type URL in call to ChaCha20Poly1305Parameters.parseParameters"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_4
    sget-object v0, La1/o;->a:La1/o;

    const-string v1, "type.googleapis.com/google.crypto.tink.AesGcmSivKey"

    iget-object v2, p1, Lh1/o;->a:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_18

    :try_start_4
    iget-object v1, p1, Lh1/o;->c:Ljava/lang/Object;

    check-cast v1, Lcom/google/crypto/tink/shaded/protobuf/j;

    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/r;->a()Lcom/google/crypto/tink/shaded/protobuf/r;

    move-result-object v2

    invoke-static {v1, v2}, Lm1/B;->D(Lcom/google/crypto/tink/shaded/protobuf/j;Lcom/google/crypto/tink/shaded/protobuf/r;)Lm1/B;

    move-result-object v1

    invoke-virtual {v1}, Lm1/B;->B()I

    move-result v2

    if-nez v2, :cond_17

    sget-object v2, Lb1/j;->k:Lb1/j;

    invoke-virtual {v1}, Lm1/B;->A()Lcom/google/crypto/tink/shaded/protobuf/j;

    move-result-object v3

    invoke-virtual {v3}, Lcom/google/crypto/tink/shaded/protobuf/j;->size()I

    move-result v3

    const/16 v4, 0x10

    if-eq v3, v4, :cond_12

    const/16 v4, 0x20

    if-ne v3, v4, :cond_11

    goto :goto_4

    :cond_11
    new-instance p1, Ljava/security/InvalidAlgorithmParameterException;

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    const-string v1, "Invalid key size %d; only 16-byte and 32-byte AES keys are supported"

    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/security/InvalidAlgorithmParameterException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_12
    :goto_4
    iget-object v4, p1, Lh1/o;->e:Ljava/lang/Object;

    check-cast v4, Lm1/r0;

    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    move-result v5

    const/4 v6, 0x1

    if-eq v5, v6, :cond_15

    const/4 v6, 0x2

    if-eq v5, v6, :cond_14

    const/4 v6, 0x3

    if-eq v5, v6, :cond_16

    const/4 v2, 0x4

    if-ne v5, v2, :cond_13

    goto :goto_5

    :cond_13
    new-instance p1, Ljava/security/GeneralSecurityException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Unable to parse OutputPrefixType: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4}, Lm1/r0;->b()I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_14
    :goto_5
    sget-object v2, Lb1/j;->j:Lb1/j;

    goto :goto_6

    :cond_15
    sget-object v2, Lb1/j;->i:Lb1/j;

    :cond_16
    :goto_6
    new-instance v4, Lb1/q;

    invoke-direct {v4, v3, v2}, Lb1/q;-><init>(ILb1/j;)V

    new-instance v2, LG1/h;

    const/16 v3, 0x9

    invoke-direct {v2, v3}, LG1/h;-><init>(I)V

    const/4 v3, 0x0

    iput-object v3, v2, LG1/h;->c:Ljava/lang/Object;

    iput-object v3, v2, LG1/h;->d:Ljava/lang/Object;

    iput-object v4, v2, LG1/h;->b:Ljava/lang/Object;

    invoke-virtual {v1}, Lm1/B;->A()Lcom/google/crypto/tink/shaded/protobuf/j;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/j;->j()[B

    move-result-object v1

    invoke-static {v1, v0}, Ll0/d;->o([BLa1/o;)Ll0/d;

    move-result-object v0

    iput-object v0, v2, LG1/h;->c:Ljava/lang/Object;

    iget-object p1, p1, Lh1/o;->f:Ljava/lang/Object;

    check-cast p1, Ljava/lang/Integer;

    iput-object p1, v2, LG1/h;->d:Ljava/lang/Object;

    invoke-virtual {v2}, LG1/h;->e()Lb1/p;

    move-result-object p1

    return-object p1

    :cond_17
    new-instance p1, Ljava/security/GeneralSecurityException;

    const-string v0, "Only version 0 keys are accepted"

    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_4
    .catch Lcom/google/crypto/tink/shaded/protobuf/F; {:try_start_4 .. :try_end_4} :catch_4

    :catch_4
    new-instance p1, Ljava/security/GeneralSecurityException;

    const-string v0, "Parsing AesGcmSivKey failed"

    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_18
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Wrong type URL in call to AesGcmSivParameters.parseParameters"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_5
    sget-object v0, La1/o;->a:La1/o;

    const-string v1, "type.googleapis.com/google.crypto.tink.AesGcmKey"

    iget-object v2, p1, Lh1/o;->a:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_20

    :try_start_5
    iget-object v1, p1, Lh1/o;->c:Ljava/lang/Object;

    check-cast v1, Lcom/google/crypto/tink/shaded/protobuf/j;

    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/r;->a()Lcom/google/crypto/tink/shaded/protobuf/r;

    move-result-object v2

    invoke-static {v1, v2}, Lm1/x;->D(Lcom/google/crypto/tink/shaded/protobuf/j;Lcom/google/crypto/tink/shaded/protobuf/r;)Lm1/x;

    move-result-object v1

    invoke-virtual {v1}, Lm1/x;->B()I

    move-result v2

    if-nez v2, :cond_1f

    sget-object v2, Lb1/j;->h:Lb1/j;

    invoke-virtual {v1}, Lm1/x;->A()Lcom/google/crypto/tink/shaded/protobuf/j;

    move-result-object v3

    invoke-virtual {v3}, Lcom/google/crypto/tink/shaded/protobuf/j;->size()I

    move-result v3

    const/16 v4, 0x10

    if-eq v3, v4, :cond_1a

    const/16 v5, 0x18

    if-eq v3, v5, :cond_1a

    const/16 v5, 0x20

    if-ne v3, v5, :cond_19

    goto :goto_7

    :cond_19
    new-instance p1, Ljava/security/InvalidAlgorithmParameterException;

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    const-string v1, "Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported"

    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/security/InvalidAlgorithmParameterException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1a
    :goto_7
    iget-object v5, p1, Lh1/o;->e:Ljava/lang/Object;

    check-cast v5, Lm1/r0;

    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    move-result v6

    const/4 v7, 0x1

    if-eq v6, v7, :cond_1d

    const/4 v7, 0x2

    if-eq v6, v7, :cond_1c

    const/4 v7, 0x3

    if-eq v6, v7, :cond_1e

    const/4 v2, 0x4

    if-ne v6, v2, :cond_1b

    goto :goto_8

    :cond_1b
    new-instance p1, Ljava/security/GeneralSecurityException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Unable to parse OutputPrefixType: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5}, Lm1/r0;->b()I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1c
    :goto_8
    sget-object v2, Lb1/j;->g:Lb1/j;

    goto :goto_9

    :cond_1d
    sget-object v2, Lb1/j;->f:Lb1/j;

    :cond_1e
    :goto_9
    new-instance v5, Lb1/n;

    const/16 v6, 0xc

    invoke-direct {v5, v3, v6, v4, v2}, Lb1/n;-><init>(IIILb1/j;)V

    new-instance v2, LG1/h;

    const/16 v3, 0x8

    invoke-direct {v2, v3}, LG1/h;-><init>(I)V

    const/4 v3, 0x0

    iput-object v3, v2, LG1/h;->c:Ljava/lang/Object;

    iput-object v3, v2, LG1/h;->d:Ljava/lang/Object;

    iput-object v5, v2, LG1/h;->b:Ljava/lang/Object;

    invoke-virtual {v1}, Lm1/x;->A()Lcom/google/crypto/tink/shaded/protobuf/j;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/j;->j()[B

    move-result-object v1

    invoke-static {v1, v0}, Ll0/d;->o([BLa1/o;)Ll0/d;

    move-result-object v0

    iput-object v0, v2, LG1/h;->c:Ljava/lang/Object;

    iget-object p1, p1, Lh1/o;->f:Ljava/lang/Object;

    check-cast p1, Ljava/lang/Integer;

    iput-object p1, v2, LG1/h;->d:Ljava/lang/Object;

    invoke-virtual {v2}, LG1/h;->d()Lb1/m;

    move-result-object p1

    return-object p1

    :cond_1f
    new-instance p1, Ljava/security/GeneralSecurityException;

    const-string v0, "Only version 0 keys are accepted"

    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_5
    .catch Lcom/google/crypto/tink/shaded/protobuf/F; {:try_start_5 .. :try_end_5} :catch_5

    :catch_5
    new-instance p1, Ljava/security/GeneralSecurityException;

    const-string v0, "Parsing AesGcmKey failed"

    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_20
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Wrong type URL in call to AesGcmParameters.parseParameters"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_6
    sget-object v0, La1/o;->a:La1/o;

    const-string v1, "type.googleapis.com/google.crypto.tink.AesEaxKey"

    iget-object v2, p1, Lh1/o;->a:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2a

    :try_start_6
    iget-object v1, p1, Lh1/o;->c:Ljava/lang/Object;

    check-cast v1, Lcom/google/crypto/tink/shaded/protobuf/j;

    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/r;->a()Lcom/google/crypto/tink/shaded/protobuf/r;

    move-result-object v2

    invoke-static {v1, v2}, Lm1/r;->F(Lcom/google/crypto/tink/shaded/protobuf/j;Lcom/google/crypto/tink/shaded/protobuf/r;)Lm1/r;

    move-result-object v1

    invoke-virtual {v1}, Lm1/r;->D()I

    move-result v2

    if-nez v2, :cond_29

    sget-object v2, Lb1/j;->e:Lb1/j;

    invoke-virtual {v1}, Lm1/r;->B()Lcom/google/crypto/tink/shaded/protobuf/j;

    move-result-object v3

    invoke-virtual {v3}, Lcom/google/crypto/tink/shaded/protobuf/j;->size()I

    move-result v3

    const/16 v4, 0x10

    if-eq v3, v4, :cond_22

    const/16 v5, 0x18

    if-eq v3, v5, :cond_22

    const/16 v5, 0x20

    if-ne v3, v5, :cond_21

    goto :goto_a

    :cond_21
    new-instance p1, Ljava/security/InvalidAlgorithmParameterException;

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    const-string v1, "Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported"

    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/security/InvalidAlgorithmParameterException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_22
    :goto_a
    invoke-virtual {v1}, Lm1/r;->C()Lm1/v;

    move-result-object v5

    invoke-virtual {v5}, Lm1/v;->A()I

    move-result v5

    const/16 v6, 0xc

    if-eq v5, v6, :cond_24

    if-ne v5, v4, :cond_23

    goto :goto_b

    :cond_23
    new-instance p1, Ljava/security/GeneralSecurityException;

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    const-string v1, "Invalid IV size in bytes %d; acceptable values have 12 or 16 bytes"

    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_24
    :goto_b
    iget-object v6, p1, Lh1/o;->e:Ljava/lang/Object;

    check-cast v6, Lm1/r0;

    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    move-result v7

    const/4 v8, 0x1

    if-eq v7, v8, :cond_27

    const/4 v8, 0x2

    if-eq v7, v8, :cond_26

    const/4 v8, 0x3

    if-eq v7, v8, :cond_28

    const/4 v2, 0x4

    if-ne v7, v2, :cond_25

    goto :goto_c

    :cond_25
    new-instance p1, Ljava/security/GeneralSecurityException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Unable to parse OutputPrefixType: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6}, Lm1/r0;->b()I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_26
    :goto_c
    sget-object v2, Lb1/j;->d:Lb1/j;

    goto :goto_d

    :cond_27
    sget-object v2, Lb1/j;->c:Lb1/j;

    :cond_28
    :goto_d
    new-instance v6, Lb1/k;

    invoke-direct {v6, v3, v5, v4, v2}, Lb1/k;-><init>(IIILb1/j;)V

    new-instance v2, LG1/h;

    const/4 v3, 0x7

    invoke-direct {v2, v3}, LG1/h;-><init>(I)V

    const/4 v3, 0x0

    iput-object v3, v2, LG1/h;->c:Ljava/lang/Object;

    iput-object v3, v2, LG1/h;->d:Ljava/lang/Object;

    iput-object v6, v2, LG1/h;->b:Ljava/lang/Object;

    invoke-virtual {v1}, Lm1/r;->B()Lcom/google/crypto/tink/shaded/protobuf/j;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/j;->j()[B

    move-result-object v1

    invoke-static {v1, v0}, Ll0/d;->o([BLa1/o;)Ll0/d;

    move-result-object v0

    iput-object v0, v2, LG1/h;->c:Ljava/lang/Object;

    iget-object p1, p1, Lh1/o;->f:Ljava/lang/Object;

    check-cast p1, Ljava/lang/Integer;

    iput-object p1, v2, LG1/h;->d:Ljava/lang/Object;

    invoke-virtual {v2}, LG1/h;->c()Lb1/i;

    move-result-object p1

    return-object p1

    :cond_29
    new-instance p1, Ljava/security/GeneralSecurityException;

    const-string v0, "Only version 0 keys are accepted"

    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_6
    .catch Lcom/google/crypto/tink/shaded/protobuf/F; {:try_start_6 .. :try_end_6} :catch_6

    :catch_6
    new-instance p1, Ljava/security/GeneralSecurityException;

    const-string v0, "Parsing AesEaxcKey failed"

    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2a
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Wrong type URL in call to AesEaxParameters.parseParameters"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    nop

    :pswitch_data_0
    .packed-switch 0x4
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method
