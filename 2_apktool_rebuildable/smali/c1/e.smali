.class public final Lc1/e;
.super Lc1/f;
.source "SourceFile"


# instance fields
.field public final synthetic c:I


# direct methods
.method public constructor <init>(I[B)V
    .locals 1

    iput p1, p0, Lc1/e;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x1

    invoke-static {p1}, LC1/a;->d(I)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0, p1, p2}, Lc1/f;->k(I[B)Lc1/d;

    move-result-object p1

    iput-object p1, p0, Lc1/f;->a:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-virtual {p0, p1, p2}, Lc1/f;->k(I[B)Lc1/d;

    move-result-object p1

    iput-object p1, p0, Lc1/f;->b:Ljava/lang/Object;

    return-void

    :cond_0
    new-instance p1, Ljava/security/GeneralSecurityException;

    const-string p2, "Can not use ChaCha20Poly1305 in FIPS-mode."

    invoke-direct {p1, p2}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public final k(I[B)Lc1/d;
    .locals 2

    iget v0, p0, Lc1/e;->c:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, Lc1/c;

    const/4 v1, 0x1

    invoke-direct {v0, p1, v1, p2}, Lc1/c;-><init>(II[B)V

    return-object v0

    :pswitch_0
    new-instance v0, Lc1/c;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1, p2}, Lc1/c;-><init>(II[B)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
