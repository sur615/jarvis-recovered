.class public abstract Li1/m;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, Lb1/f;

    const-class v1, La1/j;

    const/16 v2, 0xb

    invoke-direct {v0, v1, v2}, Lb1/f;-><init>(Ljava/lang/Class;I)V

    filled-new-array {v0}, [Lb1/f;

    move-result-object v0

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    const/4 v2, 0x0

    aget-object v3, v0, v2

    iget-object v4, v3, Lb1/f;->a:Ljava/lang/Class;

    invoke-virtual {v1, v4}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v4

    iget-object v5, v3, Lb1/f;->a:Ljava/lang/Class;

    if-nez v4, :cond_0

    invoke-virtual {v1, v5, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    aget-object v0, v0, v2

    iget-object v0, v0, Lb1/f;->a:Ljava/lang/Class;

    invoke-static {v1}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    sget v0, Lm1/s0;->CONFIG_NAME_FIELD_NUMBER:I

    :try_start_0
    invoke-static {}, Li1/m;->a()V
    :try_end_0
    .catch Ljava/security/GeneralSecurityException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    new-instance v1, Ljava/lang/ExceptionInInitializerError;

    invoke-direct {v1, v0}, Ljava/lang/ExceptionInInitializerError;-><init>(Ljava/lang/Throwable;)V

    throw v1

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "KeyTypeManager constructed with duplicate factories for primitive "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v5, v1}, LC1/a;->m(Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static a()V
    .locals 7

    sget-object v0, Li1/p;->c:Li1/p;

    invoke-static {v0}, La1/n;->g(La1/m;)V

    sget-object v0, Li1/i;->a:Li1/i;

    invoke-static {v0}, La1/n;->g(La1/m;)V

    new-instance v0, Li1/c;

    invoke-direct {v0}, Li1/c;-><init>()V

    const/4 v1, 0x1

    invoke-static {v0, v1}, La1/n;->e(Lh1/d;Z)V

    sget-object v0, Li1/l;->a:Lh1/k;

    sget-object v0, Lh1/i;->b:Lh1/i;

    sget-object v2, Li1/l;->a:Lh1/k;

    invoke-virtual {v0, v2}, Lh1/i;->e(Lh1/k;)V

    sget-object v2, Li1/l;->b:Lh1/j;

    invoke-virtual {v0, v2}, Lh1/i;->d(Lh1/j;)V

    sget-object v2, Li1/l;->c:Lh1/b;

    invoke-virtual {v0, v2}, Lh1/i;->c(Lh1/b;)V

    sget-object v2, Li1/l;->d:Lh1/a;

    invoke-virtual {v0, v2}, Lh1/i;->b(Lh1/a;)V

    sget-object v2, Lh1/h;->b:Lh1/h;

    sget-object v3, Li1/c;->f:Lh1/l;

    invoke-virtual {v2, v3}, Lh1/h;->b(Lh1/l;)V

    sget-object v3, Le1/a;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v3

    if-eqz v3, :cond_0

    return-void

    :cond_0
    new-instance v3, Li1/c;

    new-instance v4, Lb1/f;

    const-class v5, La1/j;

    const/16 v6, 0xa

    invoke-direct {v4, v5, v6}, Lb1/f;-><init>(Ljava/lang/Class;I)V

    filled-new-array {v4}, [Lb1/f;

    move-result-object v4

    const-class v5, Lm1/b;

    invoke-direct {v3, v5, v4}, Li1/c;-><init>(Ljava/lang/Class;[Lb1/f;)V

    invoke-static {v3, v1}, La1/n;->e(Lh1/d;Z)V

    sget-object v1, Li1/f;->a:Lh1/k;

    invoke-virtual {v0, v1}, Lh1/i;->e(Lh1/k;)V

    sget-object v1, Li1/f;->b:Lh1/j;

    invoke-virtual {v0, v1}, Lh1/i;->d(Lh1/j;)V

    sget-object v1, Li1/f;->c:Lh1/b;

    invoke-virtual {v0, v1}, Lh1/i;->c(Lh1/b;)V

    sget-object v1, Li1/f;->d:Lh1/a;

    invoke-virtual {v0, v1}, Lh1/i;->b(Lh1/a;)V

    sget-object v0, Li1/c;->e:Lh1/l;

    invoke-virtual {v2, v0}, Lh1/h;->b(Lh1/l;)V

    return-void
.end method
