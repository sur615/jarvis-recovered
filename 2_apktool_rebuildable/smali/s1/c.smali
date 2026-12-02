.class public final Ls1/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp1/q;


# instance fields
.field public final synthetic b:I

.field public final c:LE2/c;


# direct methods
.method public synthetic constructor <init>(LE2/c;I)V
    .locals 0

    iput p2, p0, Ls1/c;->b:I

    iput-object p1, p0, Ls1/c;->c:LE2/c;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static b(LE2/c;Lp1/d;Lw1/a;Lq1/a;)Lp1/p;
    .locals 2

    invoke-interface {p3}, Lq1/a;->value()Ljava/lang/Class;

    move-result-object v0

    new-instance v1, Lw1/a;

    invoke-direct {v1, v0}, Lw1/a;-><init>(Ljava/lang/reflect/Type;)V

    invoke-virtual {p0, v1}, LE2/c;->x(Lw1/a;)Lr1/n;

    move-result-object p0

    invoke-interface {p0}, Lr1/n;->i()Ljava/lang/Object;

    move-result-object p0

    invoke-interface {p3}, Lq1/a;->nullSafe()Z

    move-result p3

    instance-of v0, p0, Lp1/p;

    if-eqz v0, :cond_0

    check-cast p0, Lp1/p;

    goto :goto_0

    :cond_0
    instance-of v0, p0, Lp1/q;

    if-eqz v0, :cond_2

    check-cast p0, Lp1/q;

    invoke-interface {p0, p1, p2}, Lp1/q;->a(Lp1/d;Lw1/a;)Lp1/p;

    move-result-object p0

    :goto_0
    if-eqz p0, :cond_1

    if-eqz p3, :cond_1

    new-instance p1, Lp1/b;

    const/4 p2, 0x2

    invoke-direct {p1, p0, p2}, Lp1/b;-><init>(Lp1/p;I)V

    move-object p0, p1

    :cond_1
    return-object p0

    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance p3, Ljava/lang/StringBuilder;

    const-string v0, "Invalid attempt to bind an instance of "

    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, " as a @JsonAdapter for "

    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p0, p2, Lw1/a;->b:Ljava/lang/reflect/Type;

    invoke-static {p0}, Lr1/d;->i(Ljava/lang/reflect/Type;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer."

    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public final a(Lp1/d;Lw1/a;)Lp1/p;
    .locals 11

    const-class v1, Ljava/lang/Object;

    const/4 v3, 0x2

    iget-object v4, p0, Ls1/c;->c:LE2/c;

    const/4 v5, 0x1

    const/4 v6, 0x0

    const/4 v7, 0x0

    iget v8, p0, Ls1/c;->b:I

    packed-switch v8, :pswitch_data_0

    const-class v8, Ljava/util/Map;

    iget-object v9, p2, Lw1/a;->a:Ljava/lang/Class;

    invoke-virtual {v8, v9}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v10

    if-nez v10, :cond_0

    goto/16 :goto_4

    :cond_0
    const-class v6, Ljava/util/Properties;

    iget-object v10, p2, Lw1/a;->b:Ljava/lang/reflect/Type;

    if-ne v10, v6, :cond_1

    new-array v1, v3, [Ljava/lang/reflect/Type;

    const-class v3, Ljava/lang/String;

    aput-object v3, v1, v7

    aput-object v3, v1, v5

    goto :goto_0

    :cond_1
    instance-of v6, v10, Ljava/lang/reflect/WildcardType;

    if-eqz v6, :cond_2

    check-cast v10, Ljava/lang/reflect/WildcardType;

    invoke-interface {v10}, Ljava/lang/reflect/WildcardType;->getUpperBounds()[Ljava/lang/reflect/Type;

    move-result-object v6

    aget-object v10, v6, v7

    :cond_2
    invoke-virtual {v8, v9}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v6

    invoke-static {v6}, Lr1/d;->b(Z)V

    invoke-static {v10, v9, v8}, Lr1/d;->f(Ljava/lang/reflect/Type;Ljava/lang/Class;Ljava/lang/Class;)Ljava/lang/reflect/Type;

    move-result-object v6

    new-instance v8, Ljava/util/HashMap;

    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    invoke-static {v10, v9, v6, v8}, Lr1/d;->h(Ljava/lang/reflect/Type;Ljava/lang/Class;Ljava/lang/reflect/Type;Ljava/util/HashMap;)Ljava/lang/reflect/Type;

    move-result-object v6

    instance-of v8, v6, Ljava/lang/reflect/ParameterizedType;

    if-eqz v8, :cond_3

    check-cast v6, Ljava/lang/reflect/ParameterizedType;

    invoke-interface {v6}, Ljava/lang/reflect/ParameterizedType;->getActualTypeArguments()[Ljava/lang/reflect/Type;

    move-result-object v1

    goto :goto_0

    :cond_3
    new-array v3, v3, [Ljava/lang/reflect/Type;

    aput-object v1, v3, v7

    aput-object v1, v3, v5

    move-object v1, v3

    :goto_0
    aget-object v3, v1, v7

    sget-object v6, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    if-eq v3, v6, :cond_5

    const-class v6, Ljava/lang/Boolean;

    if-ne v3, v6, :cond_4

    goto :goto_2

    :cond_4
    new-instance v6, Lw1/a;

    invoke-direct {v6, v3}, Lw1/a;-><init>(Ljava/lang/reflect/Type;)V

    invoke-virtual {p1, v6}, Lp1/d;->c(Lw1/a;)Lp1/p;

    move-result-object v3

    :goto_1
    move-object v6, v3

    goto :goto_3

    :cond_5
    :goto_2
    sget-object v3, Ls1/q;->c:Ls1/g;

    goto :goto_1

    :goto_3
    aget-object v3, v1, v5

    new-instance v8, Lw1/a;

    invoke-direct {v8, v3}, Lw1/a;-><init>(Ljava/lang/reflect/Type;)V

    invoke-virtual {p1, v8}, Lp1/d;->c(Lw1/a;)Lp1/p;

    move-result-object v8

    invoke-virtual {v4, p2}, LE2/c;->x(Lw1/a;)Lr1/n;

    move-result-object v9

    new-instance v10, Ls1/e;

    aget-object v3, v1, v7

    aget-object v5, v1, v5

    move-object v0, v10

    move-object v1, p0

    move-object v2, p1

    move-object v4, v6

    move-object v6, v8

    move-object v7, v9

    invoke-direct/range {v0 .. v7}, Ls1/e;-><init>(Ls1/c;Lp1/d;Ljava/lang/reflect/Type;Lp1/p;Ljava/lang/reflect/Type;Lp1/p;Lr1/n;)V

    move-object v6, v10

    :goto_4
    return-object v6

    :pswitch_0
    const-class v1, Lq1/a;

    iget-object v3, p2, Lw1/a;->a:Ljava/lang/Class;

    invoke-virtual {v3, v1}, Ljava/lang/Class;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    move-result-object v1

    check-cast v1, Lq1/a;

    if-nez v1, :cond_6

    goto :goto_5

    :cond_6
    invoke-static {v4, p1, p2, v1}, Ls1/c;->b(LE2/c;Lp1/d;Lw1/a;Lq1/a;)Lp1/p;

    move-result-object v6

    :goto_5
    return-object v6

    :pswitch_1
    const-class v3, Ljava/util/Collection;

    iget-object v5, p2, Lw1/a;->a:Ljava/lang/Class;

    invoke-virtual {v3, v5}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v8

    if-nez v8, :cond_7

    goto :goto_6

    :cond_7
    iget-object v6, p2, Lw1/a;->b:Ljava/lang/reflect/Type;

    instance-of v8, v6, Ljava/lang/reflect/WildcardType;

    if-eqz v8, :cond_8

    check-cast v6, Ljava/lang/reflect/WildcardType;

    invoke-interface {v6}, Ljava/lang/reflect/WildcardType;->getUpperBounds()[Ljava/lang/reflect/Type;

    move-result-object v6

    aget-object v6, v6, v7

    :cond_8
    invoke-virtual {v3, v5}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v8

    invoke-static {v8}, Lr1/d;->b(Z)V

    invoke-static {v6, v5, v3}, Lr1/d;->f(Ljava/lang/reflect/Type;Ljava/lang/Class;Ljava/lang/Class;)Ljava/lang/reflect/Type;

    move-result-object v3

    new-instance v8, Ljava/util/HashMap;

    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    invoke-static {v6, v5, v3, v8}, Lr1/d;->h(Ljava/lang/reflect/Type;Ljava/lang/Class;Ljava/lang/reflect/Type;Ljava/util/HashMap;)Ljava/lang/reflect/Type;

    move-result-object v3

    instance-of v5, v3, Ljava/lang/reflect/ParameterizedType;

    if-eqz v5, :cond_9

    check-cast v3, Ljava/lang/reflect/ParameterizedType;

    invoke-interface {v3}, Ljava/lang/reflect/ParameterizedType;->getActualTypeArguments()[Ljava/lang/reflect/Type;

    move-result-object v1

    aget-object v1, v1, v7

    :cond_9
    new-instance v3, Lw1/a;

    invoke-direct {v3, v1}, Lw1/a;-><init>(Ljava/lang/reflect/Type;)V

    invoke-virtual {p1, v3}, Lp1/d;->c(Lw1/a;)Lp1/p;

    move-result-object v3

    invoke-virtual {v4, p2}, LE2/c;->x(Lw1/a;)Lr1/n;

    move-result-object v0

    new-instance v6, Ls1/b;

    invoke-direct {v6, p1, v1, v3, v0}, Ls1/b;-><init>(Lp1/d;Ljava/lang/reflect/Type;Lp1/p;Lr1/n;)V

    :goto_6
    return-object v6

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
