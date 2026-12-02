.class public final synthetic Lx2/x;
.super Lkotlin/jvm/internal/h;
.source "SourceFile"

# interfaces
.implements Lk2/q;


# static fields
.field public static final b:Lx2/x;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v6, Lx2/x;

    const-string v4, "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"

    const/4 v5, 0x0

    const/4 v1, 0x3

    const-class v2, Lw2/e;

    const-string v3, "emit"

    move-object v0, v6

    invoke-direct/range {v0 .. v5}, Lkotlin/jvm/internal/h;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sput-object v6, Lx2/x;->b:Lx2/x;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lw2/e;

    check-cast p3, Lb2/d;

    invoke-interface {p1, p2, p3}, Lw2/e;->a(Ljava/lang/Object;Lb2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
