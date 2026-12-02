.class public final Lr2/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr2/g;
.implements Lr2/d;


# static fields
.field public static final a:Lr2/e;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lr2/e;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lr2/e;->a:Lr2/e;

    return-void
.end method


# virtual methods
.method public final bridge synthetic a(I)Lr2/g;
    .locals 0

    sget-object p1, Lr2/e;->a:Lr2/e;

    return-object p1
.end method

.method public final bridge synthetic b()Lr2/g;
    .locals 1

    sget-object v0, Lr2/e;->a:Lr2/e;

    return-object v0
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 1

    sget-object v0, LY1/q;->b:LY1/q;

    return-object v0
.end method
