.class public final LH1/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ll1/a;


# instance fields
.field public a:I

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;

.field public final d:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lcom/jarvis/assistant/background/JarvisConversationService;LJ1/b;Lcom/jarvis/assistant/JarvisApp;)V
    .locals 0

    .line 17
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 18
    iput-object p1, p0, LH1/m;->b:Ljava/lang/Object;

    iput-object p2, p0, LH1/m;->c:Ljava/lang/Object;

    iput-object p3, p0, LH1/m;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljavax/crypto/spec/SecretKeySpec;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ln1/k;

    invoke-direct {v0, p0}, Ln1/k;-><init>(LH1/m;)V

    iput-object v0, p0, LH1/m;->b:Ljava/lang/Object;

    const/4 v1, 0x2

    .line 3
    invoke-static {v1}, LC1/a;->e(I)Z

    move-result v2

    if-eqz v2, :cond_6

    .line 4
    iput-object p1, p0, LH1/m;->c:Ljava/lang/Object;

    .line 5
    iput-object p2, p0, LH1/m;->d:Ljava/lang/Object;

    .line 6
    invoke-virtual {p2}, Ljavax/crypto/spec/SecretKeySpec;->getEncoded()[B

    move-result-object p2

    array-length p2, p2

    const/16 v2, 0x10

    if-lt p2, v2, :cond_5

    const/4 p2, -0x1

    .line 7
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result v2

    sparse-switch v2, :sswitch_data_0

    :goto_0
    move v1, p2

    goto :goto_1

    :sswitch_0
    const-string v1, "HMACSHA512"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x4

    goto :goto_1

    :sswitch_1
    const-string v1, "HMACSHA384"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    goto :goto_0

    :cond_1
    const/4 v1, 0x3

    goto :goto_1

    :sswitch_2
    const-string v2, "HMACSHA256"

    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_4

    goto :goto_0

    :sswitch_3
    const-string v1, "HMACSHA224"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    goto :goto_0

    :cond_2
    const/4 v1, 0x1

    goto :goto_1

    :sswitch_4
    const-string v1, "HMACSHA1"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    goto :goto_0

    :cond_3
    const/4 v1, 0x0

    :cond_4
    :goto_1
    packed-switch v1, :pswitch_data_0

    .line 8
    new-instance p2, Ljava/security/NoSuchAlgorithmException;

    const-string v0, "unknown Hmac algorithm: "

    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/security/NoSuchAlgorithmException;-><init>(Ljava/lang/String;)V

    throw p2

    :pswitch_0
    const/16 p1, 0x40

    .line 9
    iput p1, p0, LH1/m;->a:I

    goto :goto_2

    :pswitch_1
    const/16 p1, 0x30

    .line 10
    iput p1, p0, LH1/m;->a:I

    goto :goto_2

    :pswitch_2
    const/16 p1, 0x20

    .line 11
    iput p1, p0, LH1/m;->a:I

    goto :goto_2

    :pswitch_3
    const/16 p1, 0x1c

    .line 12
    iput p1, p0, LH1/m;->a:I

    goto :goto_2

    :pswitch_4
    const/16 p1, 0x14

    .line 13
    iput p1, p0, LH1/m;->a:I

    .line 14
    :goto_2
    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    return-void

    .line 15
    :cond_5
    new-instance p1, Ljava/security/InvalidAlgorithmParameterException;

    const-string p2, "key size too small, need at least 16 bytes"

    invoke-direct {p1, p2}, Ljava/security/InvalidAlgorithmParameterException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 16
    :cond_6
    new-instance p1, Ljava/security/GeneralSecurityException;

    const-string p2, "Can not use HMAC in FIPS-mode, as BoringCrypto module is not available."

    invoke-direct {p1, p2}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    throw p1

    nop

    :sswitch_data_0
    .sparse-switch
        -0x6ca99674 -> :sswitch_4
        0x1762408f -> :sswitch_3
        0x176240ee -> :sswitch_2
        0x1762450a -> :sswitch_1
        0x17624bb1 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public a(I[B)[B
    .locals 2

    iget v0, p0, LH1/m;->a:I

    if-gt p1, v0, :cond_0

    iget-object v0, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Ln1/k;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljavax/crypto/Mac;

    invoke-virtual {v1, p2}, Ljavax/crypto/Mac;->update([B)V

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljavax/crypto/Mac;

    invoke-virtual {p2}, Ljavax/crypto/Mac;->doFinal()[B

    move-result-object p2

    invoke-static {p2, p1}, Ljava/util/Arrays;->copyOf([BI)[B

    move-result-object p1

    return-object p1

    :cond_0
    new-instance p1, Ljava/security/InvalidAlgorithmParameterException;

    const-string p2, "tag size too big"

    invoke-direct {p1, p2}, Ljava/security/InvalidAlgorithmParameterException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public b(Ljava/lang/String;)V
    .locals 7

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->t:Lt2/m0;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-virtual {v0, v1}, Lt2/g0;->a(Ljava/util/concurrent/CancellationException;)V

    :cond_1
    iget-object v0, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-object v1, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->t:Lt2/m0;

    const/4 v1, 0x0

    iput-boolean v1, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->T:Z

    iget-object v0, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v2, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->k:Ljava/lang/StringBuilder;

    monitor-enter v2

    :try_start_0
    iget-object v3, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->k:Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->length()I

    move-result v3

    const/16 v4, 0x20

    if-lez v3, :cond_4

    iget-object v3, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->k:Ljava/lang/StringBuilder;

    invoke-static {v3}, Ls2/j;->R0(Ljava/lang/CharSequence;)C

    move-result v3

    if-ne v3, v4, :cond_4

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v3

    move v5, v1

    :goto_0
    if-ge v5, v3, :cond_3

    invoke-virtual {p1, v5}, Ljava/lang/String;->charAt(I)C

    move-result v6

    invoke-static {v6}, LS2/a;->E(C)Z

    move-result v6

    if-nez v6, :cond_2

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v3

    invoke-virtual {p1, v5, v3}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object p1

    goto :goto_1

    :cond_2
    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_3
    const-string p1, ""

    :goto_1
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    goto :goto_2

    :catchall_0
    move-exception p1

    goto/16 :goto_4

    :cond_4
    :goto_2
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v3

    if-lez v3, :cond_8

    iget-object v3, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->k:Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->length()I

    move-result v3

    if-lez v3, :cond_7

    iget-object v3, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->k:Ljava/lang/StringBuilder;

    invoke-static {v3}, Ls2/j;->R0(Ljava/lang/CharSequence;)C

    move-result v3

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v5

    if-eqz v5, :cond_6

    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    move-result v1

    invoke-static {v3}, Ljava/lang/Character;->isWhitespace(C)Z

    move-result v3

    if-nez v3, :cond_7

    invoke-static {v1}, Ljava/lang/Character;->isWhitespace(C)Z

    move-result v3

    if-nez v3, :cond_7

    invoke-static {v1}, Ljava/lang/Character;->isLetterOrDigit(C)Z

    move-result v3

    if-nez v3, :cond_5

    const/16 v3, 0x28

    if-eq v1, v3, :cond_5

    const/16 v3, 0x5b

    if-ne v1, v3, :cond_7

    :cond_5
    iget-object v1, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->k:Ljava/lang/StringBuilder;

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    goto :goto_3

    :cond_6
    new-instance p1, Ljava/util/NoSuchElementException;

    const-string v0, "Char sequence is empty."

    invoke-direct {p1, v0}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_7
    :goto_3
    iget-object v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->k:Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_8
    monitor-exit v2

    sget-object p1, Lcom/jarvis/assistant/background/JarvisConversationService;->R0:Lw2/v;

    iget-object v0, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->k:Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "toString(...)"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lw2/v;->g(Ljava/lang/Object;)V

    iget-object p1, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast p1, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object p1, p1, Lcom/jarvis/assistant/background/JarvisConversationService;->k:Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "toString(...)"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    const-string v1, "ROOT"

    const-string v2, "toLowerCase(...)"

    invoke-static {v0, v1, p1, v0, v2}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "JarvisService"

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Assistant text so far: \'"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "\'"

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :goto_4
    monitor-exit v2

    throw p1
.end method

.method public c([B)V
    .locals 5

    iget-object v0, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->t:Lt2/m0;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0, v1}, Lt2/g0;->a(Ljava/util/concurrent/CancellationException;)V

    :cond_0
    iget-object v0, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-object v1, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->t:Lt2/m0;

    const/4 v1, 0x0

    iput-boolean v1, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->T:Z

    iget-object v0, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p0, LH1/m;->c:Ljava/lang/Object;

    check-cast v0, LJ1/b;

    invoke-virtual {v0}, LJ1/b;->q()Z

    move-result v0

    if-eqz v0, :cond_3

    iget-object v0, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->E:Z

    if-nez v0, :cond_1

    iget-object v0, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->w0:Z

    if-nez v0, :cond_1

    iget-object v0, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->A:Ljava/lang/String;

    if-eqz v0, :cond_3

    invoke-static {v0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    iget-object p1, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast p1, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object p1, p1, Lcom/jarvis/assistant/background/JarvisConversationService;->h:LL1/h;

    if-eqz p1, :cond_2

    invoke-virtual {p1}, LL1/h;->b()V

    :cond_2
    return-void

    :cond_3
    :goto_0
    iget-object v0, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->N:Z

    if-eqz v0, :cond_5

    iget-object v0, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v1, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->O:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iget v2, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->Q:I

    array-length v3, p1

    add-int/2addr v2, v3

    const v3, 0x1e8480

    if-gt v2, v3, :cond_4

    iget-object v2, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->P:Ljava/util/ArrayList;

    array-length v3, p1

    invoke-static {p1, v3}, Ljava/util/Arrays;->copyOf([BI)[B

    move-result-object v3

    const-string v4, "copyOf(...)"

    invoke-static {v4, v3}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget v2, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->Q:I

    array-length p1, p1

    add-int/2addr v2, p1

    iput v2, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->Q:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_4
    :goto_1
    monitor-exit v1

    return-void

    :goto_2
    monitor-exit v1

    throw p1

    :cond_5
    iget v0, p0, LH1/m;->a:I

    const/4 v1, 0x1

    add-int/2addr v0, v1

    iput v0, p0, LH1/m;->a:I

    rem-int/lit8 v2, v0, 0x19

    if-ne v2, v1, :cond_6

    const-string v1, "JarvisService"

    array-length v2, p1

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Streaming audio chunk #"

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, " ("

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, " bytes) to AudioPlayer"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :cond_6
    iget-object v0, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    sget-object v1, Lcom/jarvis/assistant/data/model/ConversationState;->SPEAKING:Lcom/jarvis/assistant/data/model/ConversationState;

    invoke-virtual {v0, v1}, Lcom/jarvis/assistant/background/JarvisConversationService;->f0(Lcom/jarvis/assistant/data/model/ConversationState;)V

    iget-object v0, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->h:LL1/h;

    if-eqz v0, :cond_7

    invoke-virtual {v0, p1}, LL1/h;->a([B)V

    :cond_7
    return-void
.end method

.method public d(Ljava/lang/String;)V
    .locals 4

    sget-object v0, Lcom/jarvis/assistant/background/JarvisConversationService;->L0:Lw2/v;

    invoke-virtual {v0, p1}, Lw2/v;->g(Ljava/lang/Object;)V

    iget-object v0, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-virtual {v0}, Lcom/jarvis/assistant/background/JarvisConversationService;->h0()V

    const-string v0, "LIVE"

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    sget-object p1, Lcom/jarvis/assistant/background/JarvisConversationService;->H0:Lw2/v;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lw2/v;->g(Ljava/lang/Object;)V

    iget-object p1, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast p1, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v1, p1, Lcom/jarvis/assistant/background/JarvisConversationService;->b:Ly2/e;

    sget-object v2, Lt2/C;->a:LA2/e;

    new-instance v3, LH1/i;

    invoke-direct {v3, p1, v0}, LH1/i;-><init>(Lcom/jarvis/assistant/background/JarvisConversationService;Lb2/d;)V

    const/4 p1, 0x2

    invoke-static {v1, v2, v0, v3, p1}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    iget-object p1, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast p1, Lcom/jarvis/assistant/background/JarvisConversationService;

    const/4 v1, 0x0

    iput-boolean v1, p1, Lcom/jarvis/assistant/background/JarvisConversationService;->E:Z

    iget-object p1, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast p1, Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-boolean v1, p1, Lcom/jarvis/assistant/background/JarvisConversationService;->N:Z

    iget-object p1, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast p1, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v2, p1, Lcom/jarvis/assistant/background/JarvisConversationService;->O:Ljava/lang/Object;

    monitor-enter v2

    :try_start_0
    iget-object v3, p1, Lcom/jarvis/assistant/background/JarvisConversationService;->P:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    iput v1, p1, Lcom/jarvis/assistant/background/JarvisConversationService;->Q:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v2

    iget-object p1, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast p1, Lcom/jarvis/assistant/background/JarvisConversationService;

    iput v1, p1, Lcom/jarvis/assistant/background/JarvisConversationService;->J:I

    iget-object p1, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast p1, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object p1, p1, Lcom/jarvis/assistant/background/JarvisConversationService;->Y:Lt2/m0;

    if-eqz p1, :cond_0

    invoke-virtual {p1, v0}, Lt2/g0;->a(Ljava/util/concurrent/CancellationException;)V

    :cond_0
    iget-object p1, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast p1, Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-object v0, p1, Lcom/jarvis/assistant/background/JarvisConversationService;->Y:Lt2/m0;

    sget-object p1, Lcom/jarvis/assistant/background/JarvisConversationService;->J0:Lw2/v;

    invoke-virtual {p1}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v0

    sget-object v2, Lcom/jarvis/assistant/data/model/ConversationState;->SPEAKING:Lcom/jarvis/assistant/data/model/ConversationState;

    if-eq v0, v2, :cond_1

    invoke-virtual {p1}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object p1

    sget-object v0, Lcom/jarvis/assistant/data/model/ConversationState;->THINKING:Lcom/jarvis/assistant/data/model/ConversationState;

    if-eq p1, v0, :cond_1

    iget-object p1, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast p1, Lcom/jarvis/assistant/background/JarvisConversationService;

    sget-object v0, Lcom/jarvis/assistant/data/model/ConversationState;->IDLE:Lcom/jarvis/assistant/data/model/ConversationState;

    invoke-virtual {p1, v0}, Lcom/jarvis/assistant/background/JarvisConversationService;->f0(Lcom/jarvis/assistant/data/model/ConversationState;)V

    :cond_1
    iget-object p1, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast p1, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean p1, p1, Lcom/jarvis/assistant/background/JarvisConversationService;->s0:Z

    if-eqz p1, :cond_2

    iget-object p1, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast p1, Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-boolean v1, p1, Lcom/jarvis/assistant/background/JarvisConversationService;->s0:Z

    iget-object p1, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast p1, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean v0, p1, Lcom/jarvis/assistant/background/JarvisConversationService;->o:Z

    if-nez v0, :cond_2

    iget-object p1, p1, Lcom/jarvis/assistant/background/JarvisConversationService;->i:LM1/c;

    if-eqz p1, :cond_2

    const-string v0, "Hey Jarvis"

    invoke-virtual {p1, v0}, LM1/c;->f(Ljava/lang/String;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    monitor-exit v2

    throw p1

    :cond_2
    :goto_0
    return-void
.end method

.method public e(Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 4

    const-string v0, "message"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "GeminiLive onError: fatal="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", code="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", msg="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "JarvisService"

    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    sget-object v0, Lcom/jarvis/assistant/background/JarvisConversationService;->C0:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v0, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-virtual {v0}, Lcom/jarvis/assistant/background/JarvisConversationService;->h0()V

    new-instance v1, LH1/j;

    const/4 v2, 0x0

    invoke-direct {v1, p1, v2}, LH1/j;-><init>(Ljava/lang/String;Lb2/d;)V

    const/4 v3, 0x3

    iget-object v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->b:Ly2/e;

    invoke-static {v0, v2, v2, v1, v3}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    if-eqz p2, :cond_6

    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v0

    const v1, -0x6b538ea6

    if-eq v0, v1, :cond_4

    const v1, 0x3dfe5c81

    const-string v2, "OPEN SETTINGS"

    if-eq v0, v1, :cond_2

    const v1, 0x730fcd12

    if-eq v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const-string v0, "API_KEY_INVALID"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    goto :goto_0

    :cond_1
    sget-object p1, Lcom/jarvis/assistant/background/JarvisConversationService;->H0:Lw2/v;

    new-instance p2, LH1/O;

    const-string p3, "API KEY INVALID"

    const-string v1, "Google rejected your Gemini API key (400/403). Please verify and enter a valid API key in Settings."

    invoke-direct {p2, p3, v1, v0, v2}, LH1/O;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Lw2/v;->g(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    const-string v0, "API_KEY_MISSING"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    goto :goto_0

    :cond_3
    sget-object p1, Lcom/jarvis/assistant/background/JarvisConversationService;->H0:Lw2/v;

    new-instance p2, LH1/O;

    const-string p3, "API KEY MISSING"

    const-string v1, "No Gemini API key found. Enter your BYOK key in Settings to activate Jarvis."

    invoke-direct {p2, p3, v1, v0, v2}, LH1/O;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Lw2/v;->g(Ljava/lang/Object;)V

    goto :goto_1

    :cond_4
    const-string v0, "QUOTA_EXCEEDED"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    goto :goto_0

    :cond_5
    sget-object p1, Lcom/jarvis/assistant/background/JarvisConversationService;->H0:Lw2/v;

    new-instance p2, LH1/O;

    const-string p3, "CHECK PLAN"

    const-string v1, "API QUOTA EXHAUSTED"

    const-string v2, "Gemini API quota or rate limit exceeded. Please check your Google AI Studio plan."

    invoke-direct {p2, v1, v2, v0, p3}, LH1/O;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Lw2/v;->g(Ljava/lang/Object;)V

    goto :goto_1

    :cond_6
    :goto_0
    if-eqz p3, :cond_8

    sget-object p3, Lcom/jarvis/assistant/background/JarvisConversationService;->H0:Lw2/v;

    new-instance v0, LH1/O;

    if-nez p2, :cond_7

    const-string p2, "FATAL_ERROR"

    :cond_7
    const-string v1, "RETRY"

    const-string v2, "CONNECTION FAILED"

    invoke-direct {v0, v2, p1, p2, v1}, LH1/O;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p3, v0}, Lw2/v;->g(Ljava/lang/Object;)V

    goto :goto_1

    :cond_8
    sget-object p2, Lcom/jarvis/assistant/background/JarvisConversationService;->H0:Lw2/v;

    invoke-virtual {p2}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object p3

    if-nez p3, :cond_9

    new-instance p3, LH1/O;

    const-string v0, "RECONNECT"

    const-string v1, "CONNECTION DROP"

    const-string v2, "CONNECTION_ERROR"

    invoke-direct {p3, v1, p1, v2, v0}, LH1/O;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p2, p3}, Lw2/v;->g(Ljava/lang/Object;)V

    :cond_9
    :goto_1
    return-void
.end method

.method public f()V
    .locals 8

    iget-object v0, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->t0:Lz1/e;

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    iget-boolean v0, v0, Lz1/e;->e:Z

    if-ne v0, v1, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    move v0, v2

    :goto_0
    const-string v3, "JarvisService"

    sget-object v4, Lcom/jarvis/assistant/background/JarvisConversationService;->J0:Lw2/v;

    invoke-virtual {v4}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v5

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v7, "onInterrupted received from server (hasHeadset="

    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v7, ", state="

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v5, ")"

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v3, v5}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v3, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast v3, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean v5, v3, Lcom/jarvis/assistant/background/JarvisConversationService;->o:Z

    if-nez v5, :cond_2

    iget-object v3, v3, Lcom/jarvis/assistant/background/JarvisConversationService;->l:Ljava/lang/StringBuilder;

    invoke-static {v3}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_1

    goto :goto_1

    :cond_1
    move v3, v2

    goto :goto_2

    :cond_2
    :goto_1
    move v3, v1

    :goto_2
    iget-object v5, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast v5, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean v5, v5, Lcom/jarvis/assistant/background/JarvisConversationService;->M:Z

    if-eqz v5, :cond_3

    if-nez v3, :cond_3

    const-string v5, "JarvisService"

    const-string v6, "Preserving task state for the assistant\'s automatic continuation"

    invoke-static {v5, v6}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v5, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast v5, Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-boolean v2, v5, Lcom/jarvis/assistant/background/JarvisConversationService;->M:Z

    goto :goto_3

    :cond_3
    iget-object v5, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast v5, Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-boolean v2, v5, Lcom/jarvis/assistant/background/JarvisConversationService;->N:Z

    iget-object v5, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast v5, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v6, v5, Lcom/jarvis/assistant/background/JarvisConversationService;->O:Ljava/lang/Object;

    monitor-enter v6

    :try_start_0
    iget-object v7, v5, Lcom/jarvis/assistant/background/JarvisConversationService;->P:Ljava/util/ArrayList;

    invoke-virtual {v7}, Ljava/util/ArrayList;->clear()V

    iput v2, v5, Lcom/jarvis/assistant/background/JarvisConversationService;->Q:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    monitor-exit v6

    iget-object v5, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast v5, Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-virtual {v5}, Lcom/jarvis/assistant/background/JarvisConversationService;->P()V

    if-eqz v3, :cond_4

    iget-object v5, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast v5, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v6, v5, Lcom/jarvis/assistant/background/JarvisConversationService;->l:Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    const-string v7, "toString(...)"

    invoke-static {v7, v6}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v5, v6}, Lcom/jarvis/assistant/background/JarvisConversationService;->q(Lcom/jarvis/assistant/background/JarvisConversationService;Ljava/lang/String;)Z

    move-result v5

    if-nez v5, :cond_4

    iget-object v5, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast v5, Lcom/jarvis/assistant/background/JarvisConversationService;

    const-string v6, ""

    iput-object v6, v5, Lcom/jarvis/assistant/background/JarvisConversationService;->F:Ljava/lang/String;

    iget-object v5, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast v5, Lcom/jarvis/assistant/background/JarvisConversationService;

    iput v2, v5, Lcom/jarvis/assistant/background/JarvisConversationService;->K:I

    iget-object v5, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast v5, Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-boolean v2, v5, Lcom/jarvis/assistant/background/JarvisConversationService;->M:Z

    :cond_4
    :goto_3
    iget-object v5, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast v5, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v5, v5, Lcom/jarvis/assistant/background/JarvisConversationService;->t:Lt2/m0;

    const/4 v6, 0x0

    if-eqz v5, :cond_5

    invoke-virtual {v5, v6}, Lt2/g0;->a(Ljava/util/concurrent/CancellationException;)V

    :cond_5
    iget-object v5, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast v5, Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-object v6, v5, Lcom/jarvis/assistant/background/JarvisConversationService;->t:Lt2/m0;

    if-nez v0, :cond_6

    invoke-virtual {v4}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v0

    sget-object v5, Lcom/jarvis/assistant/data/model/ConversationState;->SPEAKING:Lcom/jarvis/assistant/data/model/ConversationState;

    if-eq v0, v5, :cond_8

    :cond_6
    iget-object v0, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->h:LL1/h;

    if-eqz v0, :cond_7

    invoke-virtual {v0}, LL1/h;->b()V

    :cond_7
    iget-object v0, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->k:Ljava/lang/StringBuilder;

    invoke-static {v0}, Ls2/n;->w0(Ljava/lang/StringBuilder;)V

    sget-object v0, Lcom/jarvis/assistant/background/JarvisConversationService;->R0:Lw2/v;

    const-string v5, ""

    invoke-virtual {v0, v5}, Lw2/v;->g(Ljava/lang/Object;)V

    :cond_8
    if-nez v3, :cond_9

    iget-object v0, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->l:Ljava/lang/StringBuilder;

    invoke-static {v0}, Ls2/n;->w0(Ljava/lang/StringBuilder;)V

    sget-object v0, Lcom/jarvis/assistant/background/JarvisConversationService;->Q0:Lw2/v;

    const-string v5, ""

    invoke-virtual {v0, v5}, Lw2/v;->g(Ljava/lang/Object;)V

    :cond_9
    iget-object v0, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-boolean v2, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->o:Z

    iput-boolean v2, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->p:Z

    iput v2, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->q:I

    iput v2, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->r:I

    iget-object v5, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->v:Ljava/io/ByteArrayOutputStream;

    monitor-enter v5

    :try_start_1
    iget-object v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->v:Ljava/io/ByteArrayOutputStream;

    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->reset()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v5

    iget-object v0, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v5, p0, LH1/m;->c:Ljava/lang/Object;

    check-cast v5, LJ1/b;

    invoke-virtual {v5}, LJ1/b;->p()Z

    move-result v5

    if-eqz v5, :cond_b

    iget-object v5, p0, LH1/m;->c:Ljava/lang/Object;

    check-cast v5, LJ1/b;

    invoke-virtual {v5}, LJ1/b;->o()Z

    move-result v5

    if-nez v5, :cond_a

    goto :goto_4

    :cond_a
    move v1, v2

    :cond_b
    :goto_4
    iput-boolean v1, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->w:Z

    invoke-virtual {v4}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lcom/jarvis/assistant/data/model/ConversationState;->SPEAKING:Lcom/jarvis/assistant/data/model/ConversationState;

    if-eq v0, v1, :cond_d

    iget-object v0, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    if-eqz v3, :cond_c

    sget-object v1, Lcom/jarvis/assistant/data/model/ConversationState;->LISTENING:Lcom/jarvis/assistant/data/model/ConversationState;

    goto :goto_5

    :cond_c
    sget-object v1, Lcom/jarvis/assistant/data/model/ConversationState;->IDLE:Lcom/jarvis/assistant/data/model/ConversationState;

    :goto_5
    invoke-virtual {v0, v1}, Lcom/jarvis/assistant/background/JarvisConversationService;->f0(Lcom/jarvis/assistant/data/model/ConversationState;)V

    :cond_d
    iget-object v0, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-virtual {v0}, Lcom/jarvis/assistant/background/JarvisConversationService;->h0()V

    return-void

    :catchall_0
    move-exception v0

    monitor-exit v5

    throw v0

    :catchall_1
    move-exception v0

    monitor-exit v6

    throw v0
.end method

.method public g(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V
    .locals 9

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iget-object v2, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast v2, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-wide v2, v2, Lcom/jarvis/assistant/background/JarvisConversationService;->x:J

    sub-long/2addr v0, v2

    const-wide/32 v2, 0x1d4c0

    cmp-long v0, v0, v2

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-gez v0, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    iget-object v3, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast v3, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean v4, v3, Lcom/jarvis/assistant/background/JarvisConversationService;->o:Z

    if-nez v4, :cond_1

    iget-object v3, v3, Lcom/jarvis/assistant/background/JarvisConversationService;->l:Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->length()I

    move-result v3

    if-nez v3, :cond_1

    move v3, v2

    goto :goto_1

    :cond_1
    move v3, v1

    :goto_1
    iget-object v4, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast v4, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean v4, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->w:Z

    if-nez v4, :cond_2

    if-nez v0, :cond_2

    if-nez v3, :cond_2

    iget-object v0, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->E:Z

    if-eqz v0, :cond_3

    :cond_2
    move v1, v2

    :cond_3
    iget-object v0, p0, LH1/m;->c:Ljava/lang/Object;

    check-cast v0, LJ1/b;

    invoke-virtual {v0}, LJ1/b;->p()Z

    move-result v0

    if-eqz v0, :cond_4

    iget-object v0, p0, LH1/m;->c:Ljava/lang/Object;

    check-cast v0, LJ1/b;

    invoke-virtual {v0}, LJ1/b;->o()Z

    move-result v0

    if-eqz v0, :cond_4

    if-nez v1, :cond_4

    const-string v0, "QUEUED tool call \'"

    const-string v1, "\' (callId="

    const-string v2, "): Owner verification pending, will execute after silence detection confirms speaker."

    invoke-static {v0, p2, v1, p1, v2}, LC1/a;->C(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "JarvisService"

    invoke-static {v1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v0, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->m0:Ljava/util/concurrent/ConcurrentLinkedQueue;

    new-instance v1, LH1/e;

    invoke-direct {v1, p1, p2, p3}, LH1/e;-><init>(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V

    invoke-virtual {v0, v1}, Ljava/util/concurrent/ConcurrentLinkedQueue;->add(Ljava/lang/Object;)Z

    return-void

    :cond_4
    iget-object v0, p0, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v7, Lt2/C;->b:LA2/d;

    new-instance v8, LH1/B;

    const/4 v6, 0x0

    move-object v1, v8

    move-object v2, v0

    move-object v3, p2

    move-object v4, p1

    move-object v5, p3

    invoke-direct/range {v1 .. v6}, LH1/B;-><init>(Lcom/jarvis/assistant/background/JarvisConversationService;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Lb2/d;)V

    const/4 p1, 0x0

    iget-object p2, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->b:Ly2/e;

    const/4 p3, 0x2

    invoke-static {p2, v7, p1, v8, p3}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    move-result-object p1

    iput-object p1, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->l0:Lt2/m0;

    return-void
.end method

.method public h()V
    .locals 17

    move-object/from16 v1, p0

    iget-object v0, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    const/4 v2, 0x0

    iput-boolean v2, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->M:Z

    iget-object v0, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->t:Lt2/m0;

    const/4 v3, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0, v3}, Lt2/g0;->a(Ljava/util/concurrent/CancellationException;)V

    :cond_0
    iget-object v0, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-object v3, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->t:Lt2/m0;

    iget-object v4, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->k:Ljava/lang/StringBuilder;

    monitor-enter v4

    :try_start_0
    iget-object v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->k:Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v5, "toString(...)"

    invoke-static {v5, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    monitor-exit v4

    iget-object v4, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v4, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean v4, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->N:Z

    const/4 v5, 0x3

    const/4 v6, 0x1

    const/16 v7, 0x8

    if-eqz v4, :cond_10

    iget-object v4, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v4, Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-boolean v2, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->N:Z

    iget-object v4, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v4, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v8, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->O:Ljava/lang/Object;

    monitor-enter v8

    :try_start_1
    iget-object v9, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->P:Ljava/util/ArrayList;

    invoke-static {v9}, LY1/i;->E0(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v9

    iget-object v10, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->P:Ljava/util/ArrayList;

    invoke-virtual {v10}, Ljava/util/ArrayList;->clear()V

    iput v2, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->Q:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    monitor-exit v8

    iget-object v4, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v4, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean v4, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->E:Z

    if-eqz v4, :cond_2

    iget-object v4, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v4, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v4, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->A:Ljava/lang/String;

    if-eqz v4, :cond_1

    invoke-static {v4}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_2

    :cond_1
    move v4, v2

    goto :goto_0

    :cond_2
    move v4, v6

    :goto_0
    iget-object v8, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v8, Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v10

    if-eqz v10, :cond_3

    iget-object v0, v8, Lcom/jarvis/assistant/background/JarvisConversationService;->A:Ljava/lang/String;

    if-nez v0, :cond_3

    const-string v0, ""

    :cond_3
    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v10

    if-eqz v10, :cond_4

    goto/16 :goto_3

    :cond_4
    invoke-static {v0}, Lcom/jarvis/assistant/background/JarvisConversationService;->M(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    invoke-static {v10}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v11

    if-eqz v11, :cond_5

    goto/16 :goto_3

    :cond_5
    invoke-static {v0}, Lcom/jarvis/assistant/background/JarvisConversationService;->L(Ljava/lang/String;)Z

    move-result v0

    iget-object v11, v8, Lcom/jarvis/assistant/background/JarvisConversationService;->R:Ljava/util/ArrayList;

    monitor-enter v11

    :try_start_2
    iget-object v12, v8, Lcom/jarvis/assistant/background/JarvisConversationService;->R:Ljava/util/ArrayList;

    if-eqz v12, :cond_7

    invoke-virtual {v12}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v13

    if-eqz v13, :cond_7

    :cond_6
    move v12, v2

    goto :goto_1

    :cond_7
    invoke-virtual {v12}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v12

    :cond_8
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_6

    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/String;

    invoke-static {v13, v10}, Lcom/jarvis/assistant/background/JarvisConversationService;->K(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v13
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-eqz v13, :cond_8

    move v12, v6

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_4

    :goto_1
    if-eqz v12, :cond_9

    if-nez v4, :cond_9

    monitor-exit v11

    goto :goto_3

    :cond_9
    :try_start_3
    iget v13, v8, Lcom/jarvis/assistant/background/JarvisConversationService;->S:I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    if-lt v13, v5, :cond_a

    if-nez v4, :cond_a

    if-nez v0, :cond_a

    monitor-exit v11

    goto :goto_3

    :cond_a
    if-nez v12, :cond_c

    :try_start_4
    iget-object v0, v8, Lcom/jarvis/assistant/background/JarvisConversationService;->R:Ljava/util/ArrayList;

    invoke-virtual {v0, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v0, v8, Lcom/jarvis/assistant/background/JarvisConversationService;->R:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-le v0, v7, :cond_b

    iget-object v0, v8, Lcom/jarvis/assistant/background/JarvisConversationService;->R:Ljava/util/ArrayList;

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    :cond_b
    iget v0, v8, Lcom/jarvis/assistant/background/JarvisConversationService;->S:I

    add-int/2addr v0, v6

    iput v0, v8, Lcom/jarvis/assistant/background/JarvisConversationService;->S:I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :cond_c
    monitor-exit v11

    invoke-interface {v9}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_f

    iget-object v0, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-interface {v9}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_d
    :goto_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_e

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, [B

    iget-object v8, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->h:LL1/h;

    if-eqz v8, :cond_d

    invoke-virtual {v8, v7}, LL1/h;->a([B)V

    goto :goto_2

    :cond_e
    const-string v0, "JarvisService"

    const-string v4, "Playing a new autonomous milestone; buffered repeated narration is discarded"

    invoke-static {v0, v4}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    goto/16 :goto_8

    :cond_f
    :goto_3
    const-string v0, "JarvisService"

    const-string v4, "Suppressing repeated or routine speech from automatic task continuation"

    invoke-static {v0, v4}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_8

    :goto_4
    monitor-exit v11

    throw v0

    :catchall_1
    move-exception v0

    monitor-exit v8

    throw v0

    :cond_10
    iget-object v4, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v4, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean v4, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->E:Z

    if-eqz v4, :cond_16

    invoke-static {v0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_16

    iget-object v4, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v4, Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lcom/jarvis/assistant/background/JarvisConversationService;->M(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v8

    if-eqz v8, :cond_11

    goto :goto_8

    :cond_11
    iget-object v8, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->R:Ljava/util/ArrayList;

    monitor-enter v8

    :try_start_5
    iget-object v9, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->R:Ljava/util/ArrayList;

    if-eqz v9, :cond_12

    invoke-virtual {v9}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v10

    if-eqz v10, :cond_12

    goto :goto_5

    :cond_12
    invoke-virtual {v9}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :cond_13
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_14

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/String;

    invoke-static {v10, v0}, Lcom/jarvis/assistant/background/JarvisConversationService;->K(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v10

    if-eqz v10, :cond_13

    goto :goto_6

    :catchall_2
    move-exception v0

    goto :goto_7

    :cond_14
    :goto_5
    iget-object v9, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->R:Ljava/util/ArrayList;

    invoke-virtual {v9, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v0, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->R:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-le v0, v7, :cond_15

    iget-object v0, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->R:Ljava/util/ArrayList;

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    :cond_15
    iget v0, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->S:I

    add-int/2addr v0, v6

    iput v0, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->S:I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    :goto_6
    monitor-exit v8

    goto :goto_8

    :goto_7
    monitor-exit v8

    throw v0

    :cond_16
    :goto_8
    iget-object v0, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->h:LL1/h;

    if-eqz v0, :cond_17

    iget-object v0, v0, LL1/h;->i:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0, v6}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    :cond_17
    iput v2, v1, LH1/m;->a:I

    iget-object v0, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-boolean v2, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->o:Z

    iput-boolean v2, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->p:Z

    iput v2, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->q:I

    iput v2, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->r:I

    sget-object v0, Lcom/jarvis/assistant/background/JarvisConversationService;->J0:Lw2/v;

    invoke-virtual {v0}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v0

    sget-object v4, Lcom/jarvis/assistant/data/model/ConversationState;->THINKING:Lcom/jarvis/assistant/data/model/ConversationState;

    if-ne v0, v4, :cond_19

    iget-object v0, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->h:LL1/h;

    if-eqz v0, :cond_18

    invoke-virtual {v0}, LL1/h;->d()Z

    move-result v0

    if-nez v0, :cond_19

    :cond_18
    iget-object v0, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    sget-object v4, Lcom/jarvis/assistant/data/model/ConversationState;->IDLE:Lcom/jarvis/assistant/data/model/ConversationState;

    invoke-virtual {v0, v4}, Lcom/jarvis/assistant/background/JarvisConversationService;->f0(Lcom/jarvis/assistant/data/model/ConversationState;)V

    :cond_19
    iget-object v0, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-boolean v2, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->T:Z

    iget-object v0, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-virtual {v0}, Lcom/jarvis/assistant/background/JarvisConversationService;->h0()V

    iget-object v0, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean v4, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->o:Z

    if-nez v4, :cond_1b

    iget-object v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->l:Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    move-result v0

    if-lez v0, :cond_1a

    goto :goto_9

    :cond_1a
    move v0, v2

    goto :goto_a

    :cond_1b
    :goto_9
    move v0, v6

    :goto_a
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v7

    iget-object v4, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v4, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-wide v9, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->x:J

    sub-long/2addr v7, v9

    const-wide/32 v9, 0x1d4c0

    cmp-long v4, v7, v9

    if-gez v4, :cond_1c

    move v4, v6

    goto :goto_b

    :cond_1c
    move v4, v2

    :goto_b
    iget-object v7, v1, LH1/m;->c:Ljava/lang/Object;

    check-cast v7, LJ1/b;

    invoke-virtual {v7}, LJ1/b;->p()Z

    move-result v7

    if-eqz v7, :cond_21

    iget-object v7, v1, LH1/m;->c:Ljava/lang/Object;

    check-cast v7, LJ1/b;

    invoke-virtual {v7}, LJ1/b;->o()Z

    move-result v7

    if-eqz v7, :cond_21

    iget-object v7, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v7, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean v7, v7, Lcom/jarvis/assistant/background/JarvisConversationService;->w:Z

    if-nez v7, :cond_21

    if-nez v4, :cond_21

    if-eqz v0, :cond_21

    iget-object v0, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->l:Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v4, "toString(...)"

    invoke-static {v4, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v4, "JarvisService"

    const-string v5, "Turn completed by NON-OWNER: Suppressing response and logging ignored."

    invoke-static {v4, v5}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v4, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v4, Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-virtual {v4}, Landroid/app/Service;->getApplication()Landroid/app/Application;

    move-result-object v4

    instance-of v5, v4, Lcom/jarvis/assistant/JarvisApp;

    if-eqz v5, :cond_1d

    move-object v3, v4

    check-cast v3, Lcom/jarvis/assistant/JarvisApp;

    :cond_1d
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v4

    if-lez v4, :cond_1e

    goto :goto_c

    :cond_1e
    const-string v0, "(Unrecognized voice)"

    :goto_c
    if-eqz v3, :cond_1f

    invoke-virtual {v3}, Lcom/jarvis/assistant/JarvisApp;->a()LG1/h;

    move-result-object v3

    const-string v4, "[Non-Owner Voice]: "

    invoke-virtual {v4, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v4, "[IGNORED] Voice not recognized as owner"

    invoke-virtual {v3, v0, v4}, LG1/h;->b(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1f
    iget-object v0, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->h:LL1/h;

    if-eqz v0, :cond_20

    invoke-virtual {v0}, LL1/h;->b()V

    :cond_20
    iget-object v0, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->k:Ljava/lang/StringBuilder;

    invoke-static {v0}, Ls2/n;->w0(Ljava/lang/StringBuilder;)V

    iget-object v0, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->l:Ljava/lang/StringBuilder;

    invoke-static {v0}, Ls2/n;->w0(Ljava/lang/StringBuilder;)V

    sget-object v0, Lcom/jarvis/assistant/background/JarvisConversationService;->R0:Lw2/v;

    const-string v3, ""

    invoke-virtual {v0, v3}, Lw2/v;->g(Ljava/lang/Object;)V

    sget-object v0, Lcom/jarvis/assistant/background/JarvisConversationService;->Q0:Lw2/v;

    const-string v3, ""

    invoke-virtual {v0, v3}, Lw2/v;->g(Ljava/lang/Object;)V

    iget-object v0, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-virtual {v0, v2}, Lcom/jarvis/assistant/background/JarvisConversationService;->d0(Z)V

    return-void

    :cond_21
    iget-object v0, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->l:Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v4, "toString(...)"

    invoke-static {v4, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v4

    if-lez v4, :cond_22

    iget-object v4, v1, LH1/m;->d:Ljava/lang/Object;

    check-cast v4, Lcom/jarvis/assistant/JarvisApp;

    invoke-virtual {v4}, Lcom/jarvis/assistant/JarvisApp;->b()Lh1/o;

    move-result-object v4

    invoke-virtual {v4, v0}, Lh1/o;->l(Ljava/lang/String;)V

    :cond_22
    iget-object v4, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v4, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v4, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->k:Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    const-string v7, "toString(...)"

    invoke-static {v7, v4}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v7, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    const-string v8, "ROOT"

    const-string v11, "toLowerCase(...)"

    invoke-static {v7, v8, v4, v7, v11}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v8, "not understand"

    invoke-static {v4, v8, v2}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v8

    if-nez v8, :cond_24

    const-string v8, "didn\'t understand"

    invoke-static {v4, v8, v2}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v8

    if-nez v8, :cond_24

    const-string v8, "don\'t understand"

    invoke-static {v4, v8, v2}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v8

    if-nez v8, :cond_24

    const-string v8, "couldn\'t understand"

    invoke-static {v4, v8, v2}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v8

    if-nez v8, :cond_24

    const-string v8, "sorry, i can\'t"

    invoke-static {v4, v8, v2}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v8

    if-nez v8, :cond_24

    const-string v8, "i\'m not sure"

    invoke-static {v4, v8, v2}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v4

    if-eqz v4, :cond_23

    goto :goto_d

    :cond_23
    move v4, v2

    goto :goto_e

    :cond_24
    :goto_d
    move v4, v6

    :goto_e
    iget-object v8, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v8, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean v8, v8, Lcom/jarvis/assistant/background/JarvisConversationService;->w0:Z

    if-nez v8, :cond_45

    if-nez v4, :cond_45

    iget-object v4, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v4, Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v8

    if-eqz v8, :cond_25

    goto/16 :goto_19

    :cond_25
    invoke-virtual {v0, v7}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v8

    const-string v11, "toLowerCase(...)"

    invoke-static {v11, v8}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v12, ".*\\b(stop|cancel task|cancel automation|bas karo|ruk jao)\\b.*"

    invoke-static {v12}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v12

    const-string v13, "compile(...)"

    invoke-static {v13, v12}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v12, v8}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v8

    invoke-virtual {v8}, Ljava/util/regex/Matcher;->matches()Z

    move-result v8

    if-eqz v8, :cond_29

    sget-object v7, LB1/n;->a:LB1/n;

    invoke-static {}, LB1/n;->t()V

    iget-object v7, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->Y:Lt2/m0;

    if-eqz v7, :cond_26

    invoke-virtual {v7, v3}, Lt2/g0;->a(Ljava/util/concurrent/CancellationException;)V

    :cond_26
    iget-object v7, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->k0:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v7}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :goto_f
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_27

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lt2/X;

    invoke-interface {v8, v3}, Lt2/X;->a(Ljava/util/concurrent/CancellationException;)V

    goto :goto_f

    :cond_27
    iget-object v7, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->l0:Lt2/m0;

    if-eqz v7, :cond_28

    invoke-virtual {v7, v3}, Lt2/g0;->a(Ljava/util/concurrent/CancellationException;)V

    :cond_28
    iput-boolean v2, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->E:Z

    iput-object v0, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->u0:Ljava/lang/String;

    const-string v0, "Okay, I stopped the current task."

    new-instance v7, LH1/f;

    invoke-direct {v7, v0, v3}, LH1/f;-><init>(Ljava/lang/String;Lb2/d;)V

    iget-object v0, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->b:Ly2/e;

    invoke-static {v0, v3, v3, v7, v5}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    goto/16 :goto_19

    :cond_29
    iget-boolean v8, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->w0:Z

    if-nez v8, :cond_44

    iget-object v8, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->u0:Ljava/lang/String;

    invoke-virtual {v0, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_2a

    goto/16 :goto_19

    :cond_2a
    invoke-virtual {v4}, Lcom/jarvis/assistant/background/JarvisConversationService;->Z()LJ1/b;

    move-result-object v8

    invoke-virtual {v8}, LJ1/b;->p()Z

    move-result v8

    const-string v12, "JarvisService"

    if-eqz v8, :cond_2b

    invoke-virtual {v4}, Lcom/jarvis/assistant/background/JarvisConversationService;->Z()LJ1/b;

    move-result-object v8

    invoke-virtual {v8}, LJ1/b;->o()Z

    move-result v8

    if-eqz v8, :cond_2b

    iget-boolean v8, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->w:Z

    if-nez v8, :cond_2b

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v7, "BLOCKED local command execution: Speaker is not verified owner! (\'"

    invoke-direct {v4, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\')"

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v12, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    goto/16 :goto_19

    :cond_2b
    new-instance v8, Ljava/lang/StringBuilder;

    const-string v13, "checkAndExecuteCommand: \'"

    invoke-direct {v8, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v13, "\'"

    invoke-virtual {v8, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-static {v12, v8}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {v4}, Landroid/app/Service;->getApplication()Landroid/app/Application;

    move-result-object v8

    instance-of v13, v8, Lcom/jarvis/assistant/JarvisApp;

    if-eqz v13, :cond_2c

    check-cast v8, Lcom/jarvis/assistant/JarvisApp;

    goto :goto_10

    :cond_2c
    move-object v8, v3

    :goto_10
    if-nez v8, :cond_2d

    goto/16 :goto_19

    :cond_2d
    iget-object v13, v8, Lcom/jarvis/assistant/JarvisApp;->k:LB/j;

    if-eqz v13, :cond_43

    iget-object v13, v13, LB/j;->e:Ljava/lang/Object;

    check-cast v13, LF1/a;

    if-eqz v13, :cond_2e

    goto :goto_11

    :cond_2e
    iget-object v13, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->y0:LS2/a;

    if-eqz v13, :cond_2f

    :goto_11
    move v13, v6

    goto :goto_12

    :cond_2f
    move v13, v2

    :goto_12
    iget-object v8, v8, Lcom/jarvis/assistant/JarvisApp;->k:LB/j;

    if-eqz v8, :cond_42

    iget-object v8, v8, LB/j;->d:Ljava/lang/Object;

    check-cast v8, Ljava/util/ArrayList;

    if-eqz v8, :cond_31

    invoke-virtual {v8}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v8

    if-eqz v8, :cond_30

    goto :goto_13

    :cond_30
    move v8, v2

    goto :goto_14

    :cond_31
    :goto_13
    move v8, v6

    :goto_14
    xor-int/2addr v8, v6

    invoke-static {v13, v8, v0}, LC1/c;->a(ZZLjava/lang/String;)LC1/E;

    move-result-object v8

    iget-object v13, v8, LC1/E;->a:LS2/a;

    instance-of v14, v13, LC1/e;

    if-eqz v14, :cond_33

    iget-object v14, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->y0:LS2/a;

    if-eqz v14, :cond_33

    iput-object v0, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->u0:Ljava/lang/String;

    iget-object v7, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->y0:LS2/a;

    iput-object v3, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->y0:LS2/a;

    check-cast v13, LC1/e;

    iget-boolean v8, v13, LC1/e;->a:Z

    if-eqz v8, :cond_32

    if-eqz v7, :cond_32

    new-instance v8, Ljava/lang/StringBuilder;

    const-string v11, "User confirmed pending command: "

    invoke-direct {v8, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-static {v12, v8}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {v4, v7, v0}, Lcom/jarvis/assistant/background/JarvisConversationService;->U(LS2/a;Ljava/lang/String;)V

    goto/16 :goto_19

    :cond_32
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v8, "User cancelled pending command: "

    invoke-direct {v0, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v12, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    const-string v0, "Okay, I won\'t do that."

    new-instance v7, LH1/f;

    invoke-direct {v7, v0, v3}, LH1/f;-><init>(Ljava/lang/String;Lb2/d;)V

    iget-object v0, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->b:Ly2/e;

    invoke-static {v0, v3, v3, v7, v5}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    goto/16 :goto_19

    :cond_33
    if-eqz v13, :cond_41

    iget v14, v8, LC1/E;->b:F

    const v15, 0x3f666666    # 0.9f

    cmpl-float v14, v14, v15

    if-ltz v14, :cond_41

    instance-of v14, v13, LC1/o;

    if-eqz v14, :cond_40

    move-object v14, v13

    check-cast v14, LC1/o;

    iget-object v15, v14, LC1/o;->a:Ljava/lang/String;

    const-string v9, "query"

    invoke-static {v9, v15}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v15}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v9, v7}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v7

    invoke-static {v11, v7}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v7}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v9

    if-eqz v9, :cond_34

    goto/16 :goto_17

    :cond_34
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v9

    if-ge v9, v5, :cond_35

    goto/16 :goto_17

    :cond_35
    sget-object v9, LC1/c;->a:Ljava/util/Set;

    invoke-interface {v9, v7}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_36

    goto/16 :goto_17

    :cond_36
    const-string v10, "\\s+"

    invoke-static {v10}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v10

    const-string v11, "compile(...)"

    invoke-static {v11, v10}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v2}, Ls2/j;->Y0(I)V

    invoke-virtual {v10, v7}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v10

    invoke-virtual {v10}, Ljava/util/regex/Matcher;->find()Z

    move-result v11

    if-nez v11, :cond_37

    invoke-virtual {v7}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, La/a;->C(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v7

    goto :goto_15

    :cond_37
    new-instance v11, Ljava/util/ArrayList;

    const/16 v15, 0xa

    invoke-direct {v11, v15}, Ljava/util/ArrayList;-><init>(I)V

    move v15, v2

    :cond_38
    invoke-static {v10, v7, v15, v11}, LC1/a;->h(Ljava/util/regex/Matcher;Ljava/lang/String;ILjava/util/ArrayList;)I

    move-result v15

    invoke-virtual {v10}, Ljava/util/regex/Matcher;->find()Z

    move-result v16

    if-nez v16, :cond_38

    invoke-static {v7, v15, v11}, LC1/a;->A(Ljava/lang/String;ILjava/util/ArrayList;)V

    move-object v7, v11

    :goto_15
    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_39
    :goto_16
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_3a

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    move-object v15, v11

    check-cast v15, Ljava/lang/String;

    invoke-static {v15}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v15

    if-nez v15, :cond_39

    invoke-virtual {v10, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_16

    :cond_3a
    invoke-virtual {v10}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_3b

    goto :goto_17

    :cond_3b
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    move-result v7

    if-ne v7, v6, :cond_3c

    invoke-virtual {v10, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v7

    if-gt v7, v5, :cond_3c

    goto :goto_17

    :cond_3c
    invoke-virtual {v10}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_3d

    goto :goto_17

    :cond_3d
    invoke-virtual {v10}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_3e
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_3f

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/String;

    invoke-interface {v9, v10}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_3e

    goto :goto_18

    :cond_3f
    :goto_17
    iput-object v0, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->u0:Ljava/lang/String;

    iput-object v13, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->y0:LS2/a;

    iget-object v0, v14, LC1/o;->a:Ljava/lang/String;

    new-instance v7, Ljava/lang/StringBuilder;

    const-string v8, "Ambiguous YouTube query \'"

    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\', asking for confirmation before playing"

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v12, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v0, v14, LC1/o;->a:Ljava/lang/String;

    const-string v7, "Did you want me to play \""

    const-string v8, "\" on YouTube? Say yes to confirm, or tell me the name again."

    invoke-static {v7, v0, v8}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    new-instance v7, LH1/f;

    invoke-direct {v7, v0, v3}, LH1/f;-><init>(Ljava/lang/String;Lb2/d;)V

    iget-object v0, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->b:Ly2/e;

    invoke-static {v0, v3, v3, v7, v5}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    goto :goto_19

    :cond_40
    :goto_18
    iput-object v0, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->u0:Ljava/lang/String;

    iget-object v7, v8, LC1/E;->c:Ljava/lang/String;

    iget v8, v8, LC1/E;->b:F

    new-instance v9, Ljava/lang/StringBuilder;

    const-string v10, "USER TEXT \u2192 Detected command ["

    invoke-direct {v9, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v7, "] confidence="

    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v7, ": "

    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v12, v7}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {v4, v13, v0}, Lcom/jarvis/assistant/background/JarvisConversationService;->U(LS2/a;Ljava/lang/String;)V

    goto :goto_19

    :cond_41
    iget v0, v8, LC1/E;->b:F

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v7, "No command match from user text (confidence="

    invoke-direct {v4, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v12, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_19

    :cond_42
    const-string v0, "whatsAppAssistant"

    invoke-static {v0}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v3

    :cond_43
    const-string v0, "whatsAppAssistant"

    invoke-static {v0}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v3

    :cond_44
    :goto_19
    iget-object v0, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v4, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->k:Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    const-string v7, "toString(...)"

    invoke-static {v7, v4}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0, v4}, Lcom/jarvis/assistant/background/JarvisConversationService;->b(Lcom/jarvis/assistant/background/JarvisConversationService;Ljava/lang/String;)V

    :cond_45
    iget-object v0, v1, LH1/m;->c:Ljava/lang/Object;

    check-cast v0, LJ1/b;

    invoke-virtual {v0}, LJ1/b;->p()Z

    move-result v0

    if-eqz v0, :cond_47

    iget-object v0, v1, LH1/m;->c:Ljava/lang/Object;

    check-cast v0, LJ1/b;

    invoke-virtual {v0}, LJ1/b;->o()Z

    move-result v0

    if-eqz v0, :cond_47

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v7

    iget-object v0, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-wide v9, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->x:J

    sub-long/2addr v7, v9

    const-wide/32 v9, 0x1d4c0

    cmp-long v0, v7, v9

    if-gez v0, :cond_46

    goto :goto_1a

    :cond_46
    iget-object v0, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-boolean v2, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->w:Z

    :cond_47
    :goto_1a
    iget-object v0, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->m0:Ljava/util/concurrent/ConcurrentLinkedQueue;

    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentLinkedQueue;->clear()V

    iget-object v0, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->A:Ljava/lang/String;

    if-eqz v0, :cond_4a

    invoke-static {v0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_48

    goto :goto_1c

    :cond_48
    iget-object v0, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->A:Ljava/lang/String;

    iget-object v4, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v4, Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-object v3, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->A:Ljava/lang/String;

    iget-object v4, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v4, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v4, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->i:LM1/c;

    if-eqz v4, :cond_49

    invoke-virtual {v4}, LM1/c;->d()Z

    move-result v4

    if-ne v4, v6, :cond_49

    move v4, v6

    goto :goto_1b

    :cond_49
    move v4, v2

    :goto_1b
    iget-object v7, v1, LH1/m;->c:Ljava/lang/Object;

    check-cast v7, LJ1/b;

    invoke-virtual {v7}, LJ1/b;->q()Z

    move-result v7

    if-nez v7, :cond_4a

    if-nez v4, :cond_4a

    const-string v4, "JarvisService"

    new-instance v7, Ljava/lang/StringBuilder;

    const-string v8, "Offline fallback: Speaking confirmation via TTS: \'"

    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v8, "\'"

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v4, v7}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v4, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v4, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v4, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->o0:Landroid/speech/tts/TextToSpeech;

    if-eqz v4, :cond_4a

    const-string v7, "task_done"

    invoke-virtual {v4, v0, v2, v3, v7}, Landroid/speech/tts/TextToSpeech;->speak(Ljava/lang/CharSequence;ILandroid/os/Bundle;Ljava/lang/String;)I

    :cond_4a
    :goto_1c
    sget-object v0, LB1/n;->a:LB1/n;

    sget-object v4, LB1/n;->b:LB1/e;

    if-eqz v4, :cond_4b

    iget-object v4, v4, LB1/e;->F:LB1/g;

    goto :goto_1d

    :cond_4b
    move-object v4, v3

    :goto_1d
    iget-object v7, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v7, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean v7, v7, Lcom/jarvis/assistant/background/JarvisConversationService;->E:Z

    if-eqz v7, :cond_4d

    sget-object v7, LB1/g;->m:LB1/g;

    if-ne v4, v7, :cond_4d

    const-string v4, "JarvisService"

    const-string v7, "Task engine already verified completion; skipping another automatic continuation"

    invoke-static {v4, v7}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v4, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v4, Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-boolean v2, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->E:Z

    iget-object v4, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v4, Lcom/jarvis/assistant/background/JarvisConversationService;

    iput v2, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->J:I

    iget-object v4, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v4, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v4, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->Y:Lt2/m0;

    if-eqz v4, :cond_4c

    invoke-virtual {v4, v3}, Lt2/g0;->a(Ljava/util/concurrent/CancellationException;)V

    :cond_4c
    iget-object v4, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v4, Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-object v3, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->Y:Lt2/m0;

    :cond_4d
    iget-object v4, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v4, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean v4, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->E:Z

    if-eqz v4, :cond_51

    iget-object v4, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v4, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget v4, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->J:I

    iget-object v7, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v7, Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-virtual {v7}, Lcom/jarvis/assistant/background/JarvisConversationService;->a0()Z

    move-result v8

    const/16 v9, 0x190

    if-eqz v8, :cond_4e

    move v7, v9

    goto :goto_1e

    :cond_4e
    iget v7, v7, Lcom/jarvis/assistant/background/JarvisConversationService;->Z:I

    :goto_1e
    if-lt v4, v7, :cond_51

    const-string v4, "JarvisService"

    iget-object v5, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v5, Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-virtual {v5}, Lcom/jarvis/assistant/background/JarvisConversationService;->a0()Z

    move-result v7

    if-eqz v7, :cond_4f

    goto :goto_1f

    :cond_4f
    iget v9, v5, Lcom/jarvis/assistant/background/JarvisConversationService;->Z:I

    :goto_1f
    new-instance v5, Ljava/lang/StringBuilder;

    const-string v7, "Autonomous task reached its step safety cap ("

    invoke-direct {v5, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v7, "). Terminating loop safety."

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v4, v5}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v4, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v4, Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-boolean v6, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->e0:Z

    iget-object v4, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v4, Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-boolean v2, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->E:Z

    sget-object v4, LB1/d;->h:LB1/d;

    const-string v5, "Reached the current action batch limit; the original task is preserved and can resume from a fresh screen."

    invoke-virtual {v0, v4, v5}, LB1/n;->p(LB1/d;Ljava/lang/String;)V

    const-string v4, "Reached the current action batch limit. Say continue to resume this same task from a fresh screen."

    invoke-virtual {v0, v4, v6}, LB1/n;->g(Ljava/lang/String;Z)V

    sget-object v4, LB1/g;->l:LB1/g;

    invoke-virtual {v0, v4}, LB1/n;->x(LB1/g;)V

    iget-object v0, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iput v2, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->J:I

    iget-object v0, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->Y:Lt2/m0;

    if-eqz v0, :cond_50

    invoke-virtual {v0, v3}, Lt2/g0;->a(Ljava/util/concurrent/CancellationException;)V

    :cond_50
    iget-object v0, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-object v3, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->Y:Lt2/m0;

    goto/16 :goto_21

    :cond_51
    iget-object v4, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v4, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean v4, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->E:Z

    if-eqz v4, :cond_57

    iget-object v4, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v4, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v4, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->k:Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    const-string v7, "toString(...)"

    invoke-static {v7, v4}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v4}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v7

    if-eqz v7, :cond_52

    const-string v4, "The Instagram bulk task is still in progress."

    :cond_52
    iget-object v7, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v7, Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v4}, Lcom/jarvis/assistant/background/JarvisConversationService;->L(Ljava/lang/String;)Z

    move-result v4

    iget-object v7, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v7, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean v7, v7, Lcom/jarvis/assistant/background/JarvisConversationService;->L:Z

    if-nez v7, :cond_54

    if-nez v4, :cond_54

    iget-object v7, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v7, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget v7, v7, Lcom/jarvis/assistant/background/JarvisConversationService;->K:I

    const/16 v8, 0x19

    if-ge v7, v8, :cond_54

    iget-object v0, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->K:I

    iget-object v2, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v2, Lcom/jarvis/assistant/background/JarvisConversationService;

    add-int/2addr v0, v6

    iput v0, v2, Lcom/jarvis/assistant/background/JarvisConversationService;->K:I

    iget-object v0, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget v10, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->K:I

    iget-object v0, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->Y:Lt2/m0;

    if-eqz v0, :cond_53

    invoke-virtual {v0, v3}, Lt2/g0;->a(Ljava/util/concurrent/CancellationException;)V

    :cond_53
    iget-object v0, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-wide v8, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->m:J

    iget-object v2, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->b:Ly2/e;

    new-instance v4, LH1/k;

    const/4 v11, 0x0

    move-object v6, v4

    move-object v7, v0

    invoke-direct/range {v6 .. v11}, LH1/k;-><init>(Lcom/jarvis/assistant/background/JarvisConversationService;JILb2/d;)V

    invoke-static {v2, v3, v3, v4, v5}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    move-result-object v2

    iput-object v2, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->Y:Lt2/m0;

    goto :goto_21

    :cond_54
    iget-object v7, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v7, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean v7, v7, Lcom/jarvis/assistant/background/JarvisConversationService;->L:Z

    if-nez v7, :cond_56

    if-eqz v4, :cond_55

    goto :goto_20

    :cond_55
    const-string v4, "JarvisService"

    const-string v7, "Auto-resume limit reached; stopping task to avoid an unattended loop"

    invoke-static {v4, v7}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v4, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v4, Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-boolean v2, v4, Lcom/jarvis/assistant/background/JarvisConversationService;->E:Z

    const-string v2, "Automatic continuation limit reached without verified completion."

    invoke-virtual {v0, v2, v6}, LB1/n;->g(Ljava/lang/String;Z)V

    iget-object v0, v1, LH1/m;->b:Ljava/lang/Object;

    check-cast v0, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->b:Ly2/e;

    new-instance v2, LH1/l;

    const/4 v4, 0x2

    invoke-direct {v2, v4, v3}, Ld2/h;-><init>(ILb2/d;)V

    invoke-static {v0, v3, v3, v2, v5}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    goto :goto_21

    :cond_56
    :goto_20
    const-string v2, "The assistant requested user clarification or confirmation."

    invoke-virtual {v0, v2, v6}, LB1/n;->g(Ljava/lang/String;Z)V

    sget-object v2, LB1/g;->l:LB1/g;

    invoke-virtual {v0, v2}, LB1/n;->x(LB1/g;)V

    :cond_57
    :goto_21
    return-void

    :catchall_3
    move-exception v0

    monitor-exit v4

    throw v0
.end method

.method public i(Ljava/lang/String;)V
    .locals 18

    move-object/from16 v0, p0

    const-string v1, "textChunk"

    move-object/from16 v2, p1

    invoke-static {v1, v2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v1, v0, LH1/m;->b:Ljava/lang/Object;

    check-cast v1, Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    iput-wide v3, v1, Lcom/jarvis/assistant/background/JarvisConversationService;->m:J

    invoke-static/range {p1 .. p1}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v2

    const/4 v3, 0x0

    const-string v4, "toString(...)"

    const/4 v5, 0x0

    const-string v6, "JarvisService"

    if-lez v2, :cond_9

    iget-object v2, v0, LH1/m;->b:Ljava/lang/Object;

    check-cast v2, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v2, v2, Lcom/jarvis/assistant/background/JarvisConversationService;->l:Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->length()I

    move-result v2

    const/4 v7, 0x1

    if-nez v2, :cond_0

    move v2, v7

    goto :goto_0

    :cond_0
    move v2, v3

    :goto_0
    if-eqz v2, :cond_1

    iget-object v8, v0, LH1/m;->b:Ljava/lang/Object;

    check-cast v8, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean v8, v8, Lcom/jarvis/assistant/background/JarvisConversationService;->E:Z

    if-eqz v8, :cond_1

    iget-object v8, v0, LH1/m;->b:Ljava/lang/Object;

    check-cast v8, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean v8, v8, Lcom/jarvis/assistant/background/JarvisConversationService;->L:Z

    if-eqz v8, :cond_1

    move v8, v7

    goto :goto_1

    :cond_1
    move v8, v3

    :goto_1
    if-eqz v8, :cond_2

    iget-object v9, v0, LH1/m;->b:Ljava/lang/Object;

    check-cast v9, Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-boolean v3, v9, Lcom/jarvis/assistant/background/JarvisConversationService;->L:Z

    sget-object v9, LB1/n;->a:LB1/n;

    invoke-virtual {v9}, LB1/n;->v()V

    :cond_2
    const-string v9, ""

    if-eqz v2, :cond_3

    iget-object v10, v0, LH1/m;->b:Ljava/lang/Object;

    check-cast v10, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean v10, v10, Lcom/jarvis/assistant/background/JarvisConversationService;->E:Z

    if-eqz v10, :cond_3

    iget-object v10, v0, LH1/m;->b:Ljava/lang/Object;

    check-cast v10, Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v10, v1}, Lcom/jarvis/assistant/background/JarvisConversationService;->q(Lcom/jarvis/assistant/background/JarvisConversationService;Ljava/lang/String;)Z

    move-result v10

    if-nez v10, :cond_3

    if-nez v8, :cond_3

    const-string v8, "New user request superseded the previous automation task; cancelling stale actions."

    invoke-static {v6, v8}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v8, v0, LH1/m;->b:Ljava/lang/Object;

    check-cast v8, Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-virtual {v8}, Lcom/jarvis/assistant/background/JarvisConversationService;->P()V

    iget-object v8, v0, LH1/m;->b:Ljava/lang/Object;

    check-cast v8, Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-object v9, v8, Lcom/jarvis/assistant/background/JarvisConversationService;->F:Ljava/lang/String;

    iget-object v8, v0, LH1/m;->b:Ljava/lang/Object;

    check-cast v8, Lcom/jarvis/assistant/background/JarvisConversationService;

    iput v3, v8, Lcom/jarvis/assistant/background/JarvisConversationService;->K:I

    iget-object v8, v0, LH1/m;->b:Ljava/lang/Object;

    check-cast v8, Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-boolean v3, v8, Lcom/jarvis/assistant/background/JarvisConversationService;->G:Z

    iget-object v8, v0, LH1/m;->b:Ljava/lang/Object;

    check-cast v8, Lcom/jarvis/assistant/background/JarvisConversationService;

    iput v3, v8, Lcom/jarvis/assistant/background/JarvisConversationService;->H:I

    iget-object v8, v0, LH1/m;->b:Ljava/lang/Object;

    check-cast v8, Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-object v5, v8, Lcom/jarvis/assistant/background/JarvisConversationService;->I:LB1/p;

    iput-boolean v3, v8, Lcom/jarvis/assistant/background/JarvisConversationService;->M:Z

    :cond_3
    if-eqz v2, :cond_7

    iget-object v2, v0, LH1/m;->b:Ljava/lang/Object;

    check-cast v2, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-boolean v2, v2, Lcom/jarvis/assistant/background/JarvisConversationService;->e0:Z

    if-eqz v2, :cond_7

    iget-object v2, v0, LH1/m;->b:Ljava/lang/Object;

    check-cast v2, Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v2, v1}, Lcom/jarvis/assistant/background/JarvisConversationService;->q(Lcom/jarvis/assistant/background/JarvisConversationService;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_4

    iget-object v2, v0, LH1/m;->b:Ljava/lang/Object;

    check-cast v2, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v2, v2, Lcom/jarvis/assistant/background/JarvisConversationService;->F:Ljava/lang/String;

    invoke-static {v2}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_4

    sget-object v2, LB1/n;->a:LB1/n;

    sget-object v2, LB1/n;->b:LB1/e;

    if-eqz v2, :cond_4

    move v2, v7

    goto :goto_2

    :cond_4
    move v2, v3

    :goto_2
    if-eqz v2, :cond_5

    const-string v8, "User requested continuation; preserving the original task and resuming from fresh UI."

    goto :goto_3

    :cond_5
    const-string v8, "New user request received: clearing automation hard stop."

    :goto_3
    invoke-static {v6, v8}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v8, v0, LH1/m;->b:Ljava/lang/Object;

    check-cast v8, Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-boolean v3, v8, Lcom/jarvis/assistant/background/JarvisConversationService;->e0:Z

    iget-object v8, v0, LH1/m;->b:Ljava/lang/Object;

    check-cast v8, Lcom/jarvis/assistant/background/JarvisConversationService;

    iput v3, v8, Lcom/jarvis/assistant/background/JarvisConversationService;->K:I

    iget-object v8, v0, LH1/m;->b:Ljava/lang/Object;

    check-cast v8, Lcom/jarvis/assistant/background/JarvisConversationService;

    iput v3, v8, Lcom/jarvis/assistant/background/JarvisConversationService;->f0:I

    iget-object v8, v0, LH1/m;->b:Ljava/lang/Object;

    check-cast v8, Lcom/jarvis/assistant/background/JarvisConversationService;

    iput v3, v8, Lcom/jarvis/assistant/background/JarvisConversationService;->i0:I

    iput-object v9, v8, Lcom/jarvis/assistant/background/JarvisConversationService;->h0:Ljava/lang/String;

    if-eqz v2, :cond_6

    iput-boolean v7, v8, Lcom/jarvis/assistant/background/JarvisConversationService;->E:Z

    iget-object v2, v0, LH1/m;->b:Ljava/lang/Object;

    check-cast v2, Lcom/jarvis/assistant/background/JarvisConversationService;

    iput v3, v2, Lcom/jarvis/assistant/background/JarvisConversationService;->J:I

    sget-object v2, LB1/n;->a:LB1/n;

    invoke-virtual {v2}, LB1/n;->v()V

    goto :goto_4

    :cond_6
    iput-boolean v3, v8, Lcom/jarvis/assistant/background/JarvisConversationService;->E:Z

    iget-object v2, v0, LH1/m;->b:Ljava/lang/Object;

    check-cast v2, Lcom/jarvis/assistant/background/JarvisConversationService;

    iput v3, v2, Lcom/jarvis/assistant/background/JarvisConversationService;->J:I

    iget-object v2, v0, LH1/m;->b:Ljava/lang/Object;

    check-cast v2, Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-object v9, v2, Lcom/jarvis/assistant/background/JarvisConversationService;->F:Ljava/lang/String;

    :cond_7
    :goto_4
    iget-object v2, v0, LH1/m;->b:Ljava/lang/Object;

    check-cast v2, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v2, v2, Lcom/jarvis/assistant/background/JarvisConversationService;->l:Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->length()I

    move-result v2

    if-lez v2, :cond_8

    iget-object v2, v0, LH1/m;->b:Ljava/lang/Object;

    check-cast v2, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v2, v2, Lcom/jarvis/assistant/background/JarvisConversationService;->l:Ljava/lang/StringBuilder;

    const-string v7, " "

    invoke-static {v2, v7}, Ls2/j;->J0(Ljava/lang/CharSequence;Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_8

    iget-object v2, v0, LH1/m;->b:Ljava/lang/Object;

    check-cast v2, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v2, v2, Lcom/jarvis/assistant/background/JarvisConversationService;->l:Ljava/lang/StringBuilder;

    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_8
    iget-object v2, v0, LH1/m;->b:Ljava/lang/Object;

    check-cast v2, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v2, v2, Lcom/jarvis/assistant/background/JarvisConversationService;->l:Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v1, Lcom/jarvis/assistant/background/JarvisConversationService;->Q0:Lw2/v;

    iget-object v2, v0, LH1/m;->b:Ljava/lang/Object;

    check-cast v2, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v2, v2, Lcom/jarvis/assistant/background/JarvisConversationService;->l:Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v4, v2}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v2}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lw2/v;->g(Ljava/lang/Object;)V

    sget-object v1, Lcom/jarvis/assistant/background/JarvisConversationService;->J0:Lw2/v;

    invoke-virtual {v1}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v1

    sget-object v2, Lcom/jarvis/assistant/data/model/ConversationState;->IDLE:Lcom/jarvis/assistant/data/model/ConversationState;

    if-ne v1, v2, :cond_9

    iget-object v1, v0, LH1/m;->b:Ljava/lang/Object;

    check-cast v1, Lcom/jarvis/assistant/background/JarvisConversationService;

    sget-object v2, Lcom/jarvis/assistant/data/model/ConversationState;->LISTENING:Lcom/jarvis/assistant/data/model/ConversationState;

    invoke-virtual {v1, v2}, Lcom/jarvis/assistant/background/JarvisConversationService;->f0(Lcom/jarvis/assistant/data/model/ConversationState;)V

    :cond_9
    iget-object v1, v0, LH1/m;->b:Ljava/lang/Object;

    check-cast v1, Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-boolean v3, v1, Lcom/jarvis/assistant/background/JarvisConversationService;->T:Z

    iget-object v1, v0, LH1/m;->b:Ljava/lang/Object;

    check-cast v1, Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-virtual {v1}, Lcom/jarvis/assistant/background/JarvisConversationService;->h0()V

    iget-object v1, v0, LH1/m;->b:Ljava/lang/Object;

    check-cast v1, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v1, v1, Lcom/jarvis/assistant/background/JarvisConversationService;->l:Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v4, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    const-string v7, "ROOT"

    const-string v8, "toLowerCase(...)"

    invoke-static {v2, v7, v1, v2, v8}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v7, v0, LH1/m;->b:Ljava/lang/Object;

    check-cast v7, Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v1, v2}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v8, v2}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v2}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v14, "thahar"

    const-string v15, "hold on"

    const-string v7, "stop"

    const-string v8, "ruk jao"

    const-string v9, "ruko"

    const-string v10, "cancel"

    const-string v11, "abort"

    const-string v12, "pause"

    const-string v13, "bas karo"

    const-string v16, "ruk ja"

    const-string v17, "band karo"

    filled-new-array/range {v7 .. v17}, [Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v7

    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_a
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_b

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    move-object v9, v8

    check-cast v9, Ljava/lang/String;

    invoke-static {v2, v9}, Lcom/jarvis/assistant/background/JarvisConversationService;->Q(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_a

    move-object v5, v8

    :cond_b
    check-cast v5, Ljava/lang/String;

    if-nez v5, :cond_c

    goto/16 :goto_7

    :cond_c
    const/4 v7, 0x6

    invoke-static {v2, v5, v3, v3, v7}, Ls2/j;->O0(Ljava/lang/CharSequence;Ljava/lang/String;IZI)I

    move-result v5

    invoke-static {v5, v2}, Ls2/j;->g1(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v5, "\\s+"

    invoke-static {v5}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v5

    const-string v7, "compile(...)"

    invoke-static {v7, v5}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v7, "input"

    invoke-static {v7, v2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v3}, Ls2/j;->Y0(I)V

    invoke-virtual {v5, v2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v5

    invoke-virtual {v5}, Ljava/util/regex/Matcher;->find()Z

    move-result v7

    if-nez v7, :cond_d

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, La/a;->C(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    goto :goto_5

    :cond_d
    new-instance v7, Ljava/util/ArrayList;

    const/16 v8, 0xa

    invoke-direct {v7, v8}, Ljava/util/ArrayList;-><init>(I)V

    :cond_e
    invoke-static {v5, v2, v3, v7}, LC1/a;->h(Ljava/util/regex/Matcher;Ljava/lang/String;ILjava/util/ArrayList;)I

    move-result v3

    invoke-virtual {v5}, Ljava/util/regex/Matcher;->find()Z

    move-result v8

    if-nez v8, :cond_e

    invoke-static {v2, v3, v7}, LC1/a;->A(Ljava/lang/String;ILjava/util/ArrayList;)V

    move-object v2, v7

    :goto_5
    const/4 v3, 0x3

    invoke-static {v2, v3}, LY1/i;->B0(Ljava/util/List;I)Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_f

    goto :goto_6

    :cond_f
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_10
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_11

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    const-string v10, "never"

    const-string v11, "without"

    const-string v7, "not"

    const-string v8, "dont"

    const-string v9, "don\'t"

    const-string v12, "mat"

    const-string v13, "nahi"

    filled-new-array/range {v7 .. v13}, [Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, LY1/h;->d0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v5

    invoke-interface {v5, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_10

    goto :goto_7

    :cond_11
    :goto_6
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Detected explicit stop/cancel in user speech: \'"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "\'. Aborting all tasks."

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v6, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v2, v0, LH1/m;->b:Ljava/lang/Object;

    check-cast v2, Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-virtual {v2}, Lcom/jarvis/assistant/background/JarvisConversationService;->P()V

    :goto_7
    iget-object v2, v0, LH1/m;->b:Ljava/lang/Object;

    check-cast v2, Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v2, v1}, Lcom/jarvis/assistant/background/JarvisConversationService;->r(Lcom/jarvis/assistant/background/JarvisConversationService;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_12

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Detected explicit background / standby command in user speech: \'"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\'"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v6, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v1, v0, LH1/m;->b:Ljava/lang/Object;

    check-cast v1, Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-virtual {v1}, Lcom/jarvis/assistant/background/JarvisConversationService;->b0()V

    iget-object v1, v0, LH1/m;->b:Ljava/lang/Object;

    check-cast v1, Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-virtual {v1}, Lcom/jarvis/assistant/background/JarvisConversationService;->T()V

    return-void

    :cond_12
    iget-object v1, v0, LH1/m;->d:Ljava/lang/Object;

    check-cast v1, Lcom/jarvis/assistant/JarvisApp;

    invoke-virtual {v1}, Lcom/jarvis/assistant/JarvisApp;->b()Lh1/o;

    move-result-object v1

    iget-object v2, v0, LH1/m;->b:Ljava/lang/Object;

    check-cast v2, Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v2, v2, Lcom/jarvis/assistant/background/JarvisConversationService;->l:Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v4, v2}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v1, v2}, Lh1/o;->l(Ljava/lang/String;)V

    return-void
.end method
