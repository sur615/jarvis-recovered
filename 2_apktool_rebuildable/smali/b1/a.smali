.class public abstract Lb1/a;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method static constructor <clinit>()V
    .locals 10

    const/4 v0, 0x1

    const/4 v1, 0x0

    new-instance v2, Lb1/f;

    const-class v3, La1/a;

    invoke-direct {v2, v3, v1}, Lb1/f;-><init>(Ljava/lang/Class;I)V

    filled-new-array {v2}, [Lb1/f;

    move-result-object v2

    new-instance v4, Ljava/util/HashMap;

    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    move v5, v1

    :goto_0
    const-string v6, "KeyTypeManager constructed with duplicate factories for primitive "

    if-ge v5, v0, :cond_1

    aget-object v7, v2, v5

    iget-object v8, v7, Lb1/f;->a:Ljava/lang/Class;

    invoke-virtual {v4, v8}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v8

    iget-object v9, v7, Lb1/f;->a:Ljava/lang/Class;

    if-nez v8, :cond_0

    invoke-virtual {v4, v9, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/2addr v5, v0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v9, v1}, LC1/a;->m(Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    aget-object v0, v2, v1

    iget-object v0, v0, Lb1/f;->a:Ljava/lang/Class;

    invoke-static {v4}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    new-instance v0, Lb1/f;

    const/4 v2, 0x3

    invoke-direct {v0, v3, v2}, Lb1/f;-><init>(Ljava/lang/Class;I)V

    filled-new-array {v0}, [Lb1/f;

    move-result-object v0

    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    aget-object v4, v0, v1

    iget-object v5, v4, Lb1/f;->a:Ljava/lang/Class;

    invoke-virtual {v2, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    iget-object v7, v4, Lb1/f;->a:Ljava/lang/Class;

    if-nez v5, :cond_8

    invoke-virtual {v2, v7, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    aget-object v0, v0, v1

    iget-object v0, v0, Lb1/f;->a:Ljava/lang/Class;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    new-instance v0, Lb1/f;

    const/4 v2, 0x4

    invoke-direct {v0, v3, v2}, Lb1/f;-><init>(Ljava/lang/Class;I)V

    filled-new-array {v0}, [Lb1/f;

    move-result-object v0

    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    aget-object v4, v0, v1

    iget-object v5, v4, Lb1/f;->a:Ljava/lang/Class;

    invoke-virtual {v2, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    iget-object v7, v4, Lb1/f;->a:Ljava/lang/Class;

    if-nez v5, :cond_7

    invoke-virtual {v2, v7, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    aget-object v0, v0, v1

    iget-object v0, v0, Lb1/f;->a:Ljava/lang/Class;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    new-instance v0, Lb1/f;

    const/4 v2, 0x2

    invoke-direct {v0, v3, v2}, Lb1/f;-><init>(Ljava/lang/Class;I)V

    filled-new-array {v0}, [Lb1/f;

    move-result-object v0

    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    aget-object v4, v0, v1

    iget-object v5, v4, Lb1/f;->a:Ljava/lang/Class;

    invoke-virtual {v2, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    iget-object v7, v4, Lb1/f;->a:Ljava/lang/Class;

    if-nez v5, :cond_6

    invoke-virtual {v2, v7, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    aget-object v0, v0, v1

    iget-object v0, v0, Lb1/f;->a:Ljava/lang/Class;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    new-instance v0, Lb1/f;

    const/4 v2, 0x6

    invoke-direct {v0, v3, v2}, Lb1/f;-><init>(Ljava/lang/Class;I)V

    filled-new-array {v0}, [Lb1/f;

    move-result-object v0

    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    aget-object v4, v0, v1

    iget-object v5, v4, Lb1/f;->a:Ljava/lang/Class;

    invoke-virtual {v2, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    iget-object v7, v4, Lb1/f;->a:Ljava/lang/Class;

    if-nez v5, :cond_5

    invoke-virtual {v2, v7, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    aget-object v0, v0, v1

    iget-object v0, v0, Lb1/f;->a:Ljava/lang/Class;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    new-instance v0, Lb1/f;

    const/4 v2, 0x7

    invoke-direct {v0, v3, v2}, Lb1/f;-><init>(Ljava/lang/Class;I)V

    filled-new-array {v0}, [Lb1/f;

    move-result-object v0

    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    aget-object v4, v0, v1

    iget-object v5, v4, Lb1/f;->a:Ljava/lang/Class;

    invoke-virtual {v2, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    iget-object v7, v4, Lb1/f;->a:Ljava/lang/Class;

    if-nez v5, :cond_4

    invoke-virtual {v2, v7, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    aget-object v0, v0, v1

    iget-object v0, v0, Lb1/f;->a:Ljava/lang/Class;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    new-instance v0, Lb1/f;

    const/4 v2, 0x5

    invoke-direct {v0, v3, v2}, Lb1/f;-><init>(Ljava/lang/Class;I)V

    filled-new-array {v0}, [Lb1/f;

    move-result-object v0

    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    aget-object v4, v0, v1

    iget-object v5, v4, Lb1/f;->a:Ljava/lang/Class;

    invoke-virtual {v2, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    iget-object v7, v4, Lb1/f;->a:Ljava/lang/Class;

    if-nez v5, :cond_3

    invoke-virtual {v2, v7, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    aget-object v0, v0, v1

    iget-object v0, v0, Lb1/f;->a:Ljava/lang/Class;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    new-instance v0, Lb1/f;

    const/16 v2, 0x8

    invoke-direct {v0, v3, v2}, Lb1/f;-><init>(Ljava/lang/Class;I)V

    filled-new-array {v0}, [Lb1/f;

    move-result-object v0

    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    aget-object v3, v0, v1

    iget-object v4, v3, Lb1/f;->a:Ljava/lang/Class;

    invoke-virtual {v2, v4}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v4

    iget-object v5, v3, Lb1/f;->a:Ljava/lang/Class;

    if-nez v4, :cond_2

    invoke-virtual {v2, v5, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    aget-object v0, v0, v1

    iget-object v0, v0, Lb1/f;->a:Ljava/lang/Class;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    sget v0, Lm1/s0;->CONFIG_NAME_FIELD_NUMBER:I

    :try_start_0
    invoke-static {}, Lb1/a;->a()V
    :try_end_0
    .catch Ljava/security/GeneralSecurityException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    new-instance v1, Ljava/lang/ExceptionInInitializerError;

    invoke-direct {v1, v0}, Ljava/lang/ExceptionInInitializerError;-><init>(Ljava/lang/Throwable;)V

    throw v1

    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v5, v1}, LC1/a;->m(Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v7, v1}, LC1/a;->m(Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_4
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v7, v1}, LC1/a;->m(Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_5
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v7, v1}, LC1/a;->m(Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_6
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v7, v1}, LC1/a;->m(Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_7
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v7, v1}, LC1/a;->m(Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_8
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v7, v1}, LC1/a;->m(Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static a()V
    .locals 12

    const/4 v0, 0x7

    const/4 v1, 0x6

    const/4 v2, 0x5

    const/4 v3, 0x4

    const/4 v4, 0x2

    const/4 v5, 0x3

    const/4 v6, 0x1

    const/4 v7, 0x0

    sget-object v8, Lb1/e;->b:Lb1/e;

    invoke-static {v8}, La1/n;->g(La1/m;)V

    invoke-static {}, Li1/m;->a()V

    new-instance v8, Lb1/h;

    new-instance v9, Lb1/f;

    const-class v10, La1/a;

    invoke-direct {v9, v10, v7}, Lb1/f;-><init>(Ljava/lang/Class;I)V

    filled-new-array {v9}, [Lb1/f;

    move-result-object v9

    const-class v11, Lm1/h;

    invoke-direct {v8, v11, v9, v7}, Lb1/h;-><init>(Ljava/lang/Class;[Lb1/f;I)V

    invoke-static {v8, v6}, La1/n;->e(Lh1/d;Z)V

    new-instance v7, Lb1/h;

    new-instance v8, Lb1/f;

    invoke-direct {v8, v10, v5}, Lb1/f;-><init>(Ljava/lang/Class;I)V

    filled-new-array {v8}, [Lb1/f;

    move-result-object v8

    const-class v9, Lm1/x;

    invoke-direct {v7, v9, v8, v4}, Lb1/h;-><init>(Ljava/lang/Class;[Lb1/f;I)V

    invoke-static {v7, v6}, La1/n;->e(Lh1/d;Z)V

    sget-object v7, Lb1/o;->a:Lh1/k;

    sget-object v7, Lh1/i;->b:Lh1/i;

    sget-object v8, Lb1/o;->a:Lh1/k;

    invoke-virtual {v7, v8}, Lh1/i;->e(Lh1/k;)V

    sget-object v8, Lb1/o;->b:Lh1/j;

    invoke-virtual {v7, v8}, Lh1/i;->d(Lh1/j;)V

    sget-object v8, Lb1/o;->c:Lh1/b;

    invoke-virtual {v7, v8}, Lh1/i;->c(Lh1/b;)V

    sget-object v8, Lb1/o;->d:Lh1/a;

    invoke-virtual {v7, v8}, Lh1/i;->b(Lh1/a;)V

    sget-object v8, Le1/a;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v8}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v8

    if-eqz v8, :cond_0

    return-void

    :cond_0
    new-instance v8, Lb1/h;

    new-instance v9, Lb1/f;

    invoke-direct {v9, v10, v4}, Lb1/f;-><init>(Ljava/lang/Class;I)V

    filled-new-array {v9}, [Lb1/f;

    move-result-object v4

    const-class v9, Lm1/r;

    invoke-direct {v8, v9, v4, v6}, Lb1/h;-><init>(Ljava/lang/Class;[Lb1/f;I)V

    invoke-static {v8, v6}, La1/n;->e(Lh1/d;Z)V

    sget-object v4, Lb1/l;->a:Lh1/k;

    invoke-virtual {v7, v4}, Lh1/i;->e(Lh1/k;)V

    sget-object v4, Lb1/l;->b:Lh1/j;

    invoke-virtual {v7, v4}, Lh1/i;->d(Lh1/j;)V

    sget-object v4, Lb1/l;->c:Lh1/b;

    invoke-virtual {v7, v4}, Lh1/i;->c(Lh1/b;)V

    sget-object v4, Lb1/l;->d:Lh1/a;

    invoke-virtual {v7, v4}, Lh1/i;->b(Lh1/a;)V

    :try_start_0
    const-string v4, "AES/GCM-SIV/NoPadding"

    invoke-static {v4}, Ljavax/crypto/Cipher;->getInstance(Ljava/lang/String;)Ljavax/crypto/Cipher;
    :try_end_0
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljavax/crypto/NoSuchPaddingException; {:try_start_0 .. :try_end_0} :catch_0

    new-instance v4, Lb1/h;

    new-instance v8, Lb1/f;

    invoke-direct {v8, v10, v3}, Lb1/f;-><init>(Ljava/lang/Class;I)V

    filled-new-array {v8}, [Lb1/f;

    move-result-object v8

    const-class v9, Lm1/B;

    invoke-direct {v4, v9, v8, v5}, Lb1/h;-><init>(Ljava/lang/Class;[Lb1/f;I)V

    invoke-static {v4, v6}, La1/n;->e(Lh1/d;Z)V

    sget-object v4, Lb1/r;->a:Lh1/k;

    invoke-virtual {v7, v4}, Lh1/i;->e(Lh1/k;)V

    sget-object v4, Lb1/r;->b:Lh1/j;

    invoke-virtual {v7, v4}, Lh1/i;->d(Lh1/j;)V

    sget-object v4, Lb1/r;->c:Lh1/b;

    invoke-virtual {v7, v4}, Lh1/i;->c(Lh1/b;)V

    sget-object v4, Lb1/r;->d:Lh1/a;

    invoke-virtual {v7, v4}, Lh1/i;->b(Lh1/a;)V

    :catch_0
    new-instance v4, Lb1/h;

    new-instance v5, Lb1/f;

    invoke-direct {v5, v10, v2}, Lb1/f;-><init>(Ljava/lang/Class;I)V

    filled-new-array {v5}, [Lb1/f;

    move-result-object v5

    const-class v7, Lm1/J;

    invoke-direct {v4, v7, v5, v3}, Lb1/h;-><init>(Ljava/lang/Class;[Lb1/f;I)V

    invoke-static {v4, v6}, La1/n;->e(Lh1/d;Z)V

    sget-object v3, Lb1/u;->a:Lh1/k;

    sget-object v3, Lh1/i;->b:Lh1/i;

    sget-object v4, Lb1/u;->a:Lh1/k;

    invoke-virtual {v3, v4}, Lh1/i;->e(Lh1/k;)V

    sget-object v4, Lb1/u;->b:Lh1/j;

    invoke-virtual {v3, v4}, Lh1/i;->d(Lh1/j;)V

    sget-object v4, Lb1/u;->c:Lh1/b;

    invoke-virtual {v3, v4}, Lh1/i;->c(Lh1/b;)V

    sget-object v4, Lb1/u;->d:Lh1/a;

    invoke-virtual {v3, v4}, Lh1/i;->b(Lh1/a;)V

    new-instance v4, Lb1/h;

    new-instance v5, Lb1/f;

    invoke-direct {v5, v10, v1}, Lb1/f;-><init>(Ljava/lang/Class;I)V

    filled-new-array {v5}, [Lb1/f;

    move-result-object v5

    const-class v7, Lm1/m0;

    invoke-direct {v4, v7, v5, v2}, Lb1/h;-><init>(Ljava/lang/Class;[Lb1/f;I)V

    invoke-static {v4, v6}, La1/n;->e(Lh1/d;Z)V

    new-instance v2, Lb1/h;

    new-instance v4, Lb1/f;

    invoke-direct {v4, v10, v0}, Lb1/f;-><init>(Ljava/lang/Class;I)V

    filled-new-array {v4}, [Lb1/f;

    move-result-object v4

    const-class v5, Lm1/p0;

    invoke-direct {v2, v5, v4, v1}, Lb1/h;-><init>(Ljava/lang/Class;[Lb1/f;I)V

    invoke-static {v2, v6}, La1/n;->e(Lh1/d;Z)V

    new-instance v1, Lb1/h;

    new-instance v2, Lb1/f;

    const/16 v4, 0x8

    invoke-direct {v2, v10, v4}, Lb1/f;-><init>(Ljava/lang/Class;I)V

    filled-new-array {v2}, [Lb1/f;

    move-result-object v2

    const-class v4, Lm1/u0;

    invoke-direct {v1, v4, v2, v0}, Lb1/h;-><init>(Ljava/lang/Class;[Lb1/f;I)V

    invoke-static {v1, v6}, La1/n;->e(Lh1/d;Z)V

    sget-object v0, Lb1/y;->a:Lh1/k;

    invoke-virtual {v3, v0}, Lh1/i;->e(Lh1/k;)V

    sget-object v0, Lb1/y;->b:Lh1/j;

    invoke-virtual {v3, v0}, Lh1/i;->d(Lh1/j;)V

    sget-object v0, Lb1/y;->c:Lh1/b;

    invoke-virtual {v3, v0}, Lh1/i;->c(Lh1/b;)V

    sget-object v0, Lb1/y;->d:Lh1/a;

    invoke-virtual {v3, v0}, Lh1/i;->b(Lh1/a;)V

    return-void
.end method
