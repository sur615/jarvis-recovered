.class public abstract Li1/l;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lh1/k;

.field public static final b:Lh1/j;

.field public static final c:Lh1/b;

.field public static final d:Lh1/a;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const-string v0, "type.googleapis.com/google.crypto.tink.HmacKey"

    invoke-static {v0}, Lh1/t;->b(Ljava/lang/String;)Lo1/a;

    move-result-object v0

    new-instance v1, Lh1/k;

    const-class v2, Li1/k;

    invoke-direct {v1, v2}, Lh1/k;-><init>(Ljava/lang/Class;)V

    sput-object v1, Li1/l;->a:Lh1/k;

    new-instance v1, Lh1/j;

    invoke-direct {v1, v0}, Lh1/j;-><init>(Lo1/a;)V

    sput-object v1, Li1/l;->b:Lh1/j;

    new-instance v1, Lh1/b;

    const-class v2, Li1/j;

    invoke-direct {v1, v2}, Lh1/b;-><init>(Ljava/lang/Class;)V

    sput-object v1, Li1/l;->c:Lh1/b;

    new-instance v1, LD2/a;

    const/16 v2, 0xc

    invoke-direct {v1, v2}, LD2/a;-><init>(I)V

    new-instance v2, Lh1/a;

    invoke-direct {v2, v0, v1}, Lh1/a;-><init>(Lo1/a;LD2/a;)V

    sput-object v2, Li1/l;->d:Lh1/a;

    return-void
.end method

.method public static a(Lm1/O;)Li1/d;
    .locals 3

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_4

    const/4 v1, 0x2

    if-eq v0, v1, :cond_3

    const/4 v1, 0x3

    if-eq v0, v1, :cond_2

    const/4 v1, 0x4

    if-eq v0, v1, :cond_1

    const/4 v1, 0x5

    if-ne v0, v1, :cond_0

    sget-object p0, Li1/d;->h:Li1/d;

    return-object p0

    :cond_0
    new-instance v0, Ljava/security/GeneralSecurityException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Unable to parse HashType: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Lm1/O;->a()I

    move-result p0

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    sget-object p0, Li1/d;->k:Li1/d;

    return-object p0

    :cond_2
    sget-object p0, Li1/d;->i:Li1/d;

    return-object p0

    :cond_3
    sget-object p0, Li1/d;->j:Li1/d;

    return-object p0

    :cond_4
    sget-object p0, Li1/d;->g:Li1/d;

    return-object p0
.end method

.method public static b(Lm1/r0;)Li1/d;
    .locals 3

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_3

    const/4 v1, 0x2

    if-eq v0, v1, :cond_2

    const/4 v1, 0x3

    if-eq v0, v1, :cond_1

    const/4 v1, 0x4

    if-ne v0, v1, :cond_0

    sget-object p0, Li1/d;->m:Li1/d;

    return-object p0

    :cond_0
    new-instance v0, Ljava/security/GeneralSecurityException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Unable to parse OutputPrefixType: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Lm1/r0;->b()I

    move-result p0

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    sget-object p0, Li1/d;->o:Li1/d;

    return-object p0

    :cond_2
    sget-object p0, Li1/d;->n:Li1/d;

    return-object p0

    :cond_3
    sget-object p0, Li1/d;->l:Li1/d;

    return-object p0
.end method
