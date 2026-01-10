package dev.mrshawn.pokeblocks.block.entity;

import dev.mrshawn.pokeblocks.Pokeblocks;
import dev.mrshawn.pokeblocks.block.ModBlocks;
import dev.mrshawn.pokeblocks.block.entity.SkibidiMewlet.PokedollGiganticSkibidiMewletBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.SkibidiMewlet.PokedollSkibidiMewletBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.absol.PokedollAbsolBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.absol.PokedollGiganticAbsolBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.absol.PokedollGiganticShinyAbsolBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.absol.PokedollShinyAbsolBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.ampharos.PokedollAmpharosBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.ampharos.PokedollGiganticAmpharosBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.ampharos.PokedollGiganticShinyAmpharosBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.ampharos.PokedollShinyAmpharosBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.applin_basket.PokedollApplinBasketBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.applin_basket.PokedollShinyApplinBasketBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.arboliva.PokedollArbolivaBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.arboliva.PokedollGiganticArbolivaBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.arboliva.PokedollGiganticShinyArbolivaBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.arboliva.PokedollShinyArbolivaBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.beartic.PokedollBearticBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.beartic.PokedollGiganticBearticBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.beartic.PokedollGiganticShinyBearticBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.beartic.PokedollShinyBearticBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.bellossom.PokedollBellossomBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.bellossom.PokedollGiganticBellossomBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.bellossom.PokedollGiganticShinyBellossomBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.bellossom.PokedollShinyBellossomBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.blastoise.PokedollBlastoiseBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.blastoise.PokedollGiganticBlastoiseBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.blastoise.PokedollGiganticShinyBlastoiseBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.blastoise.PokedollShinyBlastoiseBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.bulbasaur.PokedollBulbasaurBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.bulbasaur.PokedollGiganticBulbasaurBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.bulbasaur.PokedollGiganticShinyBulbasaurBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.bulbasaur.PokedollShinyBulbasaurBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.bulbasaur.worldPositioned.PokedollBulbasaurPosedBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.bulbasaur.worldPositioned.PokedollGiganticBulbasaurPosedBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.bulbasaur.worldPositioned.PokedollGiganticShinyBulbasaurPosedBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.bulbasaur.worldPositioned.PokedollShinyBulbasaurPosedBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.calyrex.PokedollCalyrexBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.calyrex.PokedollGiganticCalyrexBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.calyrex.PokedollGiganticShinyCalyrexBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.calyrex.PokedollShinyCalyrexBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.calyrex.animated.PokedollCalyrexAnimatedBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.calyrex.animated.PokedollGiganticCalyrexAnimatedBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.calyrex.animated.PokedollGiganticShinyCalyrexAnimatedBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.calyrex.animated.PokedollShinyCalyrexAnimatedBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.cetoddle.PokedollCetoddleBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.cetoddle.PokedollGiganticCetoddleBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.cetoddle.PokedollGiganticShinyCetoddleBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.cetoddle.PokedollShinyCetoddleBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.charmander.PokedollCharmanderBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.charmander.PokedollGiganticCharmanderBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.charmander.PokedollGiganticShinyCharmanderBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.charmander.PokedollShinyCharmanderBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.cloyster.PokedollCloysterBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.cloyster.PokedollGiganticCloysterBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.cloyster.PokedollGiganticShinyCloysterBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.cloyster.PokedollShinyCloysterBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.corviknight.PokedollCorviknightBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.corviknight.PokedollGiganticCorviknightBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.corviknight.PokedollGiganticShinyCorviknightBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.corviknight.PokedollShinyCorviknightBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.corvisquire.PokedollCorvisquireBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.corvisquire.PokedollGiganticCorvisquireBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.corvisquire.PokedollGiganticShinyCorvisquireBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.corvisquire.PokedollShinyCorvisquireBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.cubchoo.*;
import dev.mrshawn.pokeblocks.block.entity.delibird.PokedollDelibirdBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.delibird.PokedollGiganticDelibirdBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.delibird.PokedollGiganticShinyDelibirdBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.delibird.PokedollShinyDelibirdBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.dolliv.PokedollDollivBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.dolliv.PokedollGiganticDollivBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.dolliv.PokedollGiganticShinyDollivBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.dolliv.PokedollShinyDollivBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.drifloon.PokedollDrifloonBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.drifloon.PokedollGiganticDrifloonBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.drifloon.PokedollGiganticShinyDrifloonBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.drifloon.PokedollShinyDrifloonBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.eevee.PokedollEeveeBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.eevee.PokedollGiganticEeveeBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.eevee.PokedollGiganticShinyEeveeBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.eevee.PokedollShinyEeveeBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.eiscue.PokedollEiscueBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.eiscue.PokedollGiganticEiscueBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.eiscue.PokedollGiganticShinyEiscueBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.eiscue.PokedollShinyEiscueBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.figurines.*;
import dev.mrshawn.pokeblocks.block.entity.flaaffy.PokedollFlaaffyBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.flaaffy.PokedollGiganticFlaaffyBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.flaaffy.PokedollGiganticShinyFlaaffyBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.flaaffy.PokedollShinyFlaaffyBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.frigibax.PokedollFrigibaxBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.frigibax.PokedollGiganticFrigibaxBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.frigibax.PokedollGiganticShinyFrigibaxBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.frigibax.PokedollShinyFrigibaxBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.froslass.PokedollFroslassBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.froslass.PokedollGiganticFroslassBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.froslass.PokedollGiganticShinyFroslassBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.froslass.PokedollShinyFroslassBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.furret.PokedollFurretBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.furret.PokedollGiganticFurretBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.furret.PokedollGiganticShinyFurretBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.furret.PokedollShinyFurretBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.gastly.PokedollGastlyBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.gastly.PokedollGiganticGastlyBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.gastly.PokedollGiganticShinyGastlyBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.gastly.PokedollShinyGastlyBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.gengar.PokedollGengarBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.gengar.PokedollGiganticGengarBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.gengar.PokedollGiganticShinyGengarBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.gengar.PokedollShinyGengarBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.gholdengo.*;
import dev.mrshawn.pokeblocks.block.entity.glalie.PokedollGiganticGlalieBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.glalie.PokedollGiganticShinyGlalieBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.glalie.PokedollGlalieBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.glalie.PokedollShinyGlalieBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.happiny.PokedollGiganticHappinyBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.happiny.PokedollGiganticShinyHappinyBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.happiny.PokedollHappinyBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.happiny.PokedollShinyHappinyBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.headpile.EiscueHeadpileBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.headpile.EiscueShinyHeadpileBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.headpile.PokedollGiganticHeadpileBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.headpile.PokedollGiganticShinyHeadpileBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.ivysaur.PokedollGiganticIvysaurBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.ivysaur.PokedollGiganticShinyIvysaurBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.ivysaur.PokedollIvysaurBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.ivysaur.PokedollShinyIvysaurBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.kyogre.PokedollGiganticKyogreBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.kyogre.PokedollGiganticShinyKyogreBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.kyogre.PokedollKyogreBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.kyogre.PokedollShinyKyogreBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.lickitung.PokedollGiganticLickitungBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.lickitung.PokedollGiganticShinyLickitungBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.lickitung.PokedollLickitungBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.lickitung.PokedollShinyLickitungBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.luvdisc.*;
import dev.mrshawn.pokeblocks.block.entity.magikarp_fishbowl.PokedollMagikarpFishbowlBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.magikarp_fishbowl.PokedollShinyMagikarpFishbowlBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.mareep.PokedollGiganticMareepBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.mareep.PokedollGiganticShinyMareepBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.mareep.PokedollMareepBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.mareep.PokedollShinyMareepBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.marshadow.*;
import dev.mrshawn.pokeblocks.block.entity.mimikyu.PokedollGiganticMimikyuBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.mimikyu.PokedollGiganticShinyMimikyuBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.mimikyu.PokedollMimikyuBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.mimikyu.PokedollShinyMimikyuBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.munchlax.PokedollGiganticMunchlaxBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.munchlax.PokedollGiganticShinyMunchlaxBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.munchlax.PokedollMunchlaxBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.munchlax.PokedollShinyMunchlaxBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.noice.PokedollGiganticNoiceBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.noice.PokedollGiganticShinyNoiceBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.noice.PokedollNoiceBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.noice.PokedollShinyNoiceBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.palossand.PokedollGiganticPalossandBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.palossand.PokedollGiganticShinyPalossandBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.palossand.PokedollPalossandBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.palossand.PokedollShinyPalossandBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.phantump.PokedollGiganticPhantumpBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.phantump.PokedollGiganticShinyPhantumpBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.phantump.PokedollPhantumpBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.phantump.PokedollShinyPhantumpBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.piloswine.PokedollGiganticPiloswineBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.piloswine.PokedollGiganticShinyPiloswineBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.piloswine.PokedollPiloswineBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.piloswine.PokedollShinyPiloswineBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.pokemon_trophy.PokedollPokemonTrophyBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.pumpkaboo.PokedollGiganticPumpkabooBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.pumpkaboo.PokedollGiganticShinyPumpkabooBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.pumpkaboo.PokedollPumpkabooBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.pumpkaboo.PokedollShinyPumpkabooBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.quagsire.PokedollGiganticQuagsireBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.quagsire.PokedollGiganticShinyQuagsireBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.quagsire.PokedollQuagsireBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.quagsire.PokedollShinyQuagsireBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.rabsca.PokedollGiganticRabscaBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.rabsca.PokedollGiganticShinyRabscaBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.rabsca.PokedollRabscaBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.rabsca.PokedollShinyRabscaBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.rellor.PokedollGiganticRellorBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.rellor.PokedollGiganticShinyRellorBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.rellor.PokedollRellorBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.rellor.PokedollShinyRellorBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.riolu.PokedollGiganticRioluBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.riolu.PokedollGiganticShinyRioluBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.riolu.PokedollRioluBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.riolu.PokedollShinyRioluBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.rookidee.PokedollGiganticRookideeBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.rookidee.PokedollGiganticShinyRookideeBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.rookidee.PokedollRookideeBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.rookidee.PokedollShinyRookideeBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.rowlet.PokedollGiganticRowletBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.rowlet.PokedollGiganticShinyRowletBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.rowlet.PokedollRowletBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.rowlet.PokedollShinyRowletBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.sableye.PokedollGiganticSableyeBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.sableye.PokedollGiganticShinySableyeBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.sableye.PokedollSableyeBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.sableye.PokedollShinySableyeBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.sandygast.PokedollGiganticSandygastBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.sandygast.PokedollGiganticShinySandygastBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.sandygast.PokedollSandygastBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.sandygast.PokedollShinySandygastBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.sentret.PokedollGiganticSentretBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.sentret.PokedollGiganticShinySentretBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.sentret.PokedollSentretBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.sentret.PokedollShinySentretBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.shellder.PokedollGiganticShellderBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.shellder.PokedollGiganticShinyShellderBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.shellder.PokedollShellderBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.shellder.PokedollShinyShellderBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.smoliv.PokedollGiganticShinySmolivBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.smoliv.PokedollGiganticSmolivBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.smoliv.PokedollShinySmolivBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.smoliv.PokedollSmolivBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.snorlax.PokedollGiganticShinySnorlaxBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.snorlax.PokedollGiganticSnorlaxBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.snorlax.PokedollShinySnorlaxBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.snorlax.PokedollSnorlaxBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.snorunt.PokedollGiganticShinySnoruntBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.snorunt.PokedollGiganticSnoruntBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.snorunt.PokedollShinySnoruntBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.snorunt.PokedollSnoruntBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.snorunt.snorunt_family.PokedollGiganticShinySnoruntFamilyBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.snorunt.snorunt_family.PokedollGiganticSnoruntFamilyBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.snorunt.snorunt_family.PokedollShinySnoruntFamilyBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.snorunt.snorunt_family.PokedollSnoruntFamilyBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.spheal.PokedollGiganticShinySphealBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.spheal.PokedollGiganticSphealBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.spheal.PokedollShinySphealBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.spheal.PokedollSphealBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.squirtle.PokedollGiganticShinySquirtleBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.squirtle.PokedollGiganticSquirtleBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.squirtle.PokedollShinySquirtleBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.squirtle.PokedollSquirtleBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.stonjourner.PokedollGiganticShinyStonjournerBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.stonjourner.PokedollGiganticStonjournerBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.stonjourner.PokedollShinyStonjournerBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.stonjourner.PokedollStonjournerBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.swinub.PokedollGiganticShinySwinubBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.swinub.PokedollGiganticSwinubBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.swinub.PokedollShinySwinubBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.swinub.PokedollSwinubBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.treecko.PokedollGiganticShinyTreeckoBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.treecko.PokedollGiganticTreeckoBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.treecko.PokedollShinyTreeckoBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.treecko.PokedollTreeckoBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.trevenant.PokedollGiganticShinyTrevenantBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.trevenant.PokedollGiganticTrevenantBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.trevenant.PokedollShinyTrevenantBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.trevenant.PokedollTrevenantBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.tropius.PokedollGiganticShinyTropiusBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.tropius.PokedollGiganticTropiusBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.tropius.PokedollShinyTropiusBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.tropius.PokedollTropiusBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.venusaur.PokedollGiganticShinyVenusaurBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.venusaur.PokedollGiganticVenusaurBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.venusaur.PokedollShinyVenusaurBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.venusaur.PokedollVenusaurBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.wailmer.PokedollGiganticShinyWailmerBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.wailmer.PokedollGiganticWailmerBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.wailmer.PokedollShinyWailmerBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.wailmer.PokedollWailmerBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.wailord.PokedollGiganticShinyWailordBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.wailord.PokedollGiganticWailordBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.wailord.PokedollShinyWailordBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.wailord.PokedollWailordBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.wartortle.PokedollGiganticShinyWartortleBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.wartortle.PokedollGiganticWartortleBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.wartortle.PokedollShinyWartortleBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.wartortle.PokedollWartortleBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.washing_machine.PokedollGiganticWashingMachineBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.washing_machine.PokedollWashingMachineBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.wooper.PokedollGiganticShinyWooperBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.wooper.PokedollGiganticWooperBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.wooper.PokedollShinyWooperBlockEntity;
import dev.mrshawn.pokeblocks.block.entity.wooper.PokedollWooperBlockEntity;
import dev.mrshawn.pokeblocks.constants.PokeIDs;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.core.registries.BuiltInRegistries;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.Registries;

public class ModBlockEntities {

	public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, Pokeblocks.MOD_ID);

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollCalyrexBlockEntity>> POKEDOLL_CALYREX_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_CALYREX, () -> BlockEntityType.Builder.of(PokedollCalyrexBlockEntity::new, ModBlocks.POKEDOLL_CALYREX.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyCalyrexBlockEntity>> POKEDOLL_SHINY_CALYREX_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_CALYREX, () -> BlockEntityType.Builder.of(PokedollShinyCalyrexBlockEntity::new, ModBlocks.POKEDOLL_SHINY_CALYREX.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollCalyrexAnimatedBlockEntity>> POKEDOLL_CALYREX_ANIMATED_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_CALYREX_ANIMATED, () -> BlockEntityType.Builder.of(PokedollCalyrexAnimatedBlockEntity::new, ModBlocks.POKEDOLL_CALYREX_ANIMATED.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyCalyrexAnimatedBlockEntity>> POKEDOLL_SHINY_CALYREX_ANIMATED_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_CALYREX_ANIMATED, () -> BlockEntityType.Builder.of(PokedollShinyCalyrexAnimatedBlockEntity::new, ModBlocks.POKEDOLL_SHINY_CALYREX_ANIMATED.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollBulbasaurBlockEntity>> POKEDOLL_BULBASAUR_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_BULBASAUR, () -> BlockEntityType.Builder.of(PokedollBulbasaurBlockEntity::new, ModBlocks.POKEDOLL_BULBASAUR.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyBulbasaurBlockEntity>> POKEDOLL_SHINY_BULBASAUR_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_BULBASAUR, () -> BlockEntityType.Builder.of(PokedollShinyBulbasaurBlockEntity::new, ModBlocks.POKEDOLL_SHINY_BULBASAUR.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollBulbasaurPosedBlockEntity>> POKEDOLL_BULBASAUR_POSED_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_BULBASAUR_POSED, () -> BlockEntityType.Builder.of(PokedollBulbasaurPosedBlockEntity::new, ModBlocks.POKEDOLL_BULBASAUR_POSED.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyBulbasaurPosedBlockEntity>> POKEDOLL_SHINY_BULBASAUR_POSED_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_BULBASAUR_POSED, () -> BlockEntityType.Builder.of(PokedollShinyBulbasaurPosedBlockEntity::new, ModBlocks.POKEDOLL_SHINY_BULBASAUR_POSED.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollSquirtleBlockEntity>> POKEDOLL_SQUIRTLE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SQUIRTLE, () -> BlockEntityType.Builder.of(PokedollSquirtleBlockEntity::new, ModBlocks.POKEDOLL_SQUIRTLE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinySquirtleBlockEntity>> POKEDOLL_SHINY_SQUIRTLE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_SQUIRTLE, () -> BlockEntityType.Builder.of(PokedollShinySquirtleBlockEntity::new, ModBlocks.POKEDOLL_SHINY_SQUIRTLE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollCharmanderBlockEntity>> POKEDOLL_CHARMANDER_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_CHARMANDER, () -> BlockEntityType.Builder.of(PokedollCharmanderBlockEntity::new, ModBlocks.POKEDOLL_CHARMANDER.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyCharmanderBlockEntity>> POKEDOLL_SHINY_CHARMANDER_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_CHARMANDER, () -> BlockEntityType.Builder.of(PokedollShinyCharmanderBlockEntity::new, ModBlocks.POKEDOLL_SHINY_CHARMANDER.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollLickitungBlockEntity>> POKEDOLL_LICKITUNG_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_LICKITUNG, () -> BlockEntityType.Builder.of(PokedollLickitungBlockEntity::new, ModBlocks.POKEDOLL_LICKITUNG.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyLickitungBlockEntity>> POKEDOLL_SHINY_LICKITUNG_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_LICKITUNG, () -> BlockEntityType.Builder.of(PokedollShinyLickitungBlockEntity::new, ModBlocks.POKEDOLL_SHINY_LICKITUNG.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollMareepBlockEntity>> POKEDOLL_MAREEP_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_MAREEP, () -> BlockEntityType.Builder.of(PokedollMareepBlockEntity::new, ModBlocks.POKEDOLL_MAREEP.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyMareepBlockEntity>> POKEDOLL_SHINY_MAREEP_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_MAREEP, () -> BlockEntityType.Builder.of(PokedollShinyMareepBlockEntity::new, ModBlocks.POKEDOLL_SHINY_MAREEP.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollFlaaffyBlockEntity>> POKEDOLL_FLAAFFY_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_FLAAFFY, () -> BlockEntityType.Builder.of(PokedollFlaaffyBlockEntity::new, ModBlocks.POKEDOLL_FLAAFFY.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyFlaaffyBlockEntity>> POKEDOLL_SHINY_FLAAFFY_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_FLAAFFY, () -> BlockEntityType.Builder.of(PokedollShinyFlaaffyBlockEntity::new, ModBlocks.POKEDOLL_SHINY_FLAAFFY.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollSmolivBlockEntity>> POKEDOLL_SMOLIV_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SMOLIV, () -> BlockEntityType.Builder.of(PokedollSmolivBlockEntity::new, ModBlocks.POKEDOLL_SMOLIV.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinySmolivBlockEntity>> POKEDOLL_SHINY_SMOLIV_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_SMOLIV, () -> BlockEntityType.Builder.of(PokedollShinySmolivBlockEntity::new, ModBlocks.POKEDOLL_SHINY_SMOLIV.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollDollivBlockEntity>> POKEDOLL_DOLLIV_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_DOLLIV, () -> BlockEntityType.Builder.of(PokedollDollivBlockEntity::new, ModBlocks.POKEDOLL_DOLLIV.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyDollivBlockEntity>> POKEDOLL_SHINY_DOLLIV_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_DOLLIV, () -> BlockEntityType.Builder.of(PokedollShinyDollivBlockEntity::new, ModBlocks.POKEDOLL_SHINY_DOLLIV.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollArbolivaBlockEntity>> POKEDOLL_ARBOLIVA_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_ARBOLIVA, () -> BlockEntityType.Builder.of(PokedollArbolivaBlockEntity::new, ModBlocks.POKEDOLL_ARBOLIVA.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyArbolivaBlockEntity>> POKEDOLL_SHINY_ARBOLIVA_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_ARBOLIVA, () -> BlockEntityType.Builder.of(PokedollShinyArbolivaBlockEntity::new, ModBlocks.POKEDOLL_SHINY_ARBOLIVA.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollWashingMachineBlockEntity>> POKEDOLL_WASHING_MACHINE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_WASHING_MACHINE, () -> BlockEntityType.Builder.of(PokedollWashingMachineBlockEntity::new, ModBlocks.POKEDOLL_WASHING_MACHINE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollSnorlaxBlockEntity>> POKEDOLL_SNORLAX_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SNORLAX, () -> BlockEntityType.Builder.of(PokedollSnorlaxBlockEntity::new, ModBlocks.POKEDOLL_SNORLAX.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinySnorlaxBlockEntity>> POKEDOLL_SHINY_SNORLAX_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_SNORLAX, () -> BlockEntityType.Builder.of(PokedollShinySnorlaxBlockEntity::new, ModBlocks.POKEDOLL_SHINY_SNORLAX.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollAmpharosBlockEntity>> POKEDOLL_AMPHAROS_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_AMPHAROS, () -> BlockEntityType.Builder.of(PokedollAmpharosBlockEntity::new, ModBlocks.POKEDOLL_AMPHAROS.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyAmpharosBlockEntity>> POKEDOLL_SHINY_AMPHAROS_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_AMPHAROS, () -> BlockEntityType.Builder.of(PokedollShinyAmpharosBlockEntity::new, ModBlocks.POKEDOLL_SHINY_AMPHAROS.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollSentretBlockEntity>> POKEDOLL_SENTRET_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SENTRET, () -> BlockEntityType.Builder.of(PokedollSentretBlockEntity::new, ModBlocks.POKEDOLL_SENTRET.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinySentretBlockEntity>> POKEDOLL_SHINY_SENTRET_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_SENTRET, () -> BlockEntityType.Builder.of(PokedollShinySentretBlockEntity::new, ModBlocks.POKEDOLL_SHINY_SENTRET.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollFurretBlockEntity>> POKEDOLL_FURRET_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_FURRET, () -> BlockEntityType.Builder.of(PokedollFurretBlockEntity::new, ModBlocks.POKEDOLL_FURRET.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyFurretBlockEntity>> POKEDOLL_SHINY_FURRET_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_FURRET, () -> BlockEntityType.Builder.of(PokedollShinyFurretBlockEntity::new, ModBlocks.POKEDOLL_SHINY_FURRET.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollApplinBasketBlockEntity>> POKEDOLL_APPLIN_BASKET_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.APPLIN_BASKET, () -> BlockEntityType.Builder.of(PokedollApplinBasketBlockEntity::new, ModBlocks.POKEDOLL_APPLIN_BASKET.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyApplinBasketBlockEntity>> POKEDOLL_SHINY_APPLIN_BASKET_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.SHINY_APPLIN_BASKET, () -> BlockEntityType.Builder.of(PokedollShinyApplinBasketBlockEntity::new, ModBlocks.POKEDOLL_SHINY_APPLIN_BASKET.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollMunchlaxBlockEntity>> POKEDOLL_MUNCHLAX_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_MUNCHLAX, () -> BlockEntityType.Builder.of(PokedollMunchlaxBlockEntity::new, ModBlocks.POKEDOLL_MUNCHLAX.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyMunchlaxBlockEntity>> POKEDOLL_SHINY_MUNCHLAX_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_MUNCHLAX, () -> BlockEntityType.Builder.of(PokedollShinyMunchlaxBlockEntity::new, ModBlocks.POKEDOLL_SHINY_MUNCHLAX.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollRabscaBlockEntity>> POKEDOLL_RABSCA_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_RABSCA, () -> BlockEntityType.Builder.of(PokedollRabscaBlockEntity::new, ModBlocks.POKEDOLL_RABSCA.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyRabscaBlockEntity>> POKEDOLL_SHINY_RABSCA_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_RABSCA, () -> BlockEntityType.Builder.of(PokedollShinyRabscaBlockEntity::new, ModBlocks.POKEDOLL_SHINY_RABSCA.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollRellorBlockEntity>> POKEDOLL_RELLOR_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_RELLOR, () -> BlockEntityType.Builder.of(PokedollRellorBlockEntity::new, ModBlocks.POKEDOLL_RELLOR.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyRellorBlockEntity>> POKEDOLL_SHINY_RELLOR_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_RELLOR, () -> BlockEntityType.Builder.of(PokedollShinyRellorBlockEntity::new, ModBlocks.POKEDOLL_SHINY_RELLOR.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollWartortleBlockEntity>> POKEDOLL_WARTORTLE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_WARTORTLE, () -> BlockEntityType.Builder.of(PokedollWartortleBlockEntity::new, ModBlocks.POKEDOLL_WARTORTLE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyWartortleBlockEntity>> POKEDOLL_SHINY_WARTORTLE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_WARTORTLE, () -> BlockEntityType.Builder.of(PokedollShinyWartortleBlockEntity::new, ModBlocks.POKEDOLL_SHINY_WARTORTLE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollSableyeBlockEntity>> POKEDOLL_SABLEYE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SABLEYE, () -> BlockEntityType.Builder.of(PokedollSableyeBlockEntity::new, ModBlocks.POKEDOLL_SABLEYE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinySableyeBlockEntity>> POKEDOLL_SHINY_SABLEYE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_SABLEYE, () -> BlockEntityType.Builder.of(PokedollShinySableyeBlockEntity::new, ModBlocks.POKEDOLL_SHINY_SABLEYE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollAbsolBlockEntity>> POKEDOLL_ABSOL_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_ABSOL, () -> BlockEntityType.Builder.of(PokedollAbsolBlockEntity::new, ModBlocks.POKEDOLL_ABSOL.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyAbsolBlockEntity>> POKEDOLL_SHINY_ABSOL_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_ABSOL, () -> BlockEntityType.Builder.of(PokedollShinyAbsolBlockEntity::new, ModBlocks.POKEDOLL_SHINY_ABSOL.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollHappinyBlockEntity>> POKEDOLL_HAPPINY_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_HAPPINY, () -> BlockEntityType.Builder.of(PokedollHappinyBlockEntity::new, ModBlocks.POKEDOLL_HAPPINY.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyHappinyBlockEntity>> POKEDOLL_SHINY_HAPPINY_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_HAPPINY, () -> BlockEntityType.Builder.of(PokedollShinyHappinyBlockEntity::new, ModBlocks.POKEDOLL_SHINY_HAPPINY.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollIvysaurBlockEntity>> POKEDOLL_IVYSAUR_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_IVYSAUR, () -> BlockEntityType.Builder.of(PokedollIvysaurBlockEntity::new, ModBlocks.POKEDOLL_IVYSAUR.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyIvysaurBlockEntity>> POKEDOLL_SHINY_IVYSAUR_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_IVYSAUR, () -> BlockEntityType.Builder.of(PokedollShinyIvysaurBlockEntity::new, ModBlocks.POKEDOLL_SHINY_IVYSAUR.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollVenusaurBlockEntity>> POKEDOLL_VENUSAUR_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_VENUSAUR, () -> BlockEntityType.Builder.of(PokedollVenusaurBlockEntity::new, ModBlocks.POKEDOLL_VENUSAUR.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyVenusaurBlockEntity>> POKEDOLL_SHINY_VENUSAUR_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_VENUSAUR, () -> BlockEntityType.Builder.of(PokedollShinyVenusaurBlockEntity::new, ModBlocks.POKEDOLL_SHINY_VENUSAUR.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollAiruhseaFigurineBlockEntity>> POKEDOLL_AIRUHSEA_FIGURINE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.AIRUHSEA_FIGURINE, () -> BlockEntityType.Builder.of(PokedollAiruhseaFigurineBlockEntity::new, ModBlocks.POKEDOLL_AIRUHSEA_FIGURINE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollDamorgoFigurineBlockEntity>> POKEDOLL_DAMORGO_FIGURINE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.DAMORGO_FIGURINE, () -> BlockEntityType.Builder.of(PokedollDamorgoFigurineBlockEntity::new, ModBlocks.POKEDOLL_DAMORGO_FIGURINE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollDoncheadleFigurineBlockEntity>> POKEDOLL_DONCHEADLE_FIGURINE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.DONCHEADLE_FIGURINE, () -> BlockEntityType.Builder.of(PokedollDoncheadleFigurineBlockEntity::new, ModBlocks.POKEDOLL_DONCHEADLE_FIGURINE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollMagikarpFishbowlBlockEntity>> POKEDOLL_MAGIKARP_FISHBOWL_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.MAGIKARP_FISHBOWL, () -> BlockEntityType.Builder.of(PokedollMagikarpFishbowlBlockEntity::new, ModBlocks.POKEDOLL_MAGIKARP_FISHBOWL.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyMagikarpFishbowlBlockEntity>> POKEDOLL_SHINY_MAGIKARP_FISHBOWL_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.SHINY_MAGIKARP_FISHBOWL, () -> BlockEntityType.Builder.of(PokedollShinyMagikarpFishbowlBlockEntity::new, ModBlocks.POKEDOLL_SHINY_MAGIKARP_FISHBOWL.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollPokemonTrophyBlockEntity>> POKEDOLL_POKEMON_TROPHY_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEMON_TROPHY, () -> BlockEntityType.Builder.of(PokedollPokemonTrophyBlockEntity::new, ModBlocks.POKEDOLL_POKEMON_TROPHY.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollBlastoiseBlockEntity>> POKEDOLL_BLASTOISE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_BLASTOISE, () -> BlockEntityType.Builder.of(PokedollBlastoiseBlockEntity::new, ModBlocks.POKEDOLL_BLASTOISE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyBlastoiseBlockEntity>> POKEDOLL_SHINY_BLASTOISE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_BLASTOISE, () -> BlockEntityType.Builder.of(PokedollShinyBlastoiseBlockEntity::new, ModBlocks.POKEDOLL_SHINY_BLASTOISE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollSwinubBlockEntity>> POKEDOLL_SWINUB_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SWINUB, () -> BlockEntityType.Builder.of(PokedollSwinubBlockEntity::new, ModBlocks.POKEDOLL_SWINUB.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinySwinubBlockEntity>> POKEDOLL_SHINY_SWINUB_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_SWINUB, () -> BlockEntityType.Builder.of(PokedollShinySwinubBlockEntity::new, ModBlocks.POKEDOLL_SHINY_SWINUB.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollWooperBlockEntity>> POKEDOLL_WOOPER_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_WOOPER, () -> BlockEntityType.Builder.of(PokedollWooperBlockEntity::new, ModBlocks.POKEDOLL_WOOPER.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyWooperBlockEntity>> POKEDOLL_SHINY_WOOPER_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_WOOPER, () -> BlockEntityType.Builder.of(PokedollShinyWooperBlockEntity::new, ModBlocks.POKEDOLL_SHINY_WOOPER.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollQuagsireBlockEntity>> POKEDOLL_QUAGSIRE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_QUAGSIRE, () -> BlockEntityType.Builder.of(PokedollQuagsireBlockEntity::new, ModBlocks.POKEDOLL_QUAGSIRE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyQuagsireBlockEntity>> POKEDOLL_SHINY_QUAGSIRE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_QUAGSIRE, () -> BlockEntityType.Builder.of(PokedollShinyQuagsireBlockEntity::new, ModBlocks.POKEDOLL_SHINY_QUAGSIRE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticAbsolBlockEntity>> GIGANTIC_POKEDOLL_ABSOL_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_ABSOL, () -> BlockEntityType.Builder.of(PokedollGiganticAbsolBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_ABSOL.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyAbsolBlockEntity>> GIGANTIC_POKEDOLL_SHINY_ABSOL_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_ABSOL, () -> BlockEntityType.Builder.of(PokedollGiganticShinyAbsolBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_ABSOL.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticAmpharosBlockEntity>> GIGANTIC_POKEDOLL_AMPHAROS_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_AMPHAROS, () -> BlockEntityType.Builder.of(PokedollGiganticAmpharosBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_AMPHAROS.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyAmpharosBlockEntity>> GIGANTIC_POKEDOLL_SHINY_AMPHAROS_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_AMPHAROS, () -> BlockEntityType.Builder.of(PokedollGiganticShinyAmpharosBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_AMPHAROS.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticArbolivaBlockEntity>> GIGANTIC_POKEDOLL_ARBOLIVA_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_ARBOLIVA, () -> BlockEntityType.Builder.of(PokedollGiganticArbolivaBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_ARBOLIVA.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyArbolivaBlockEntity>> GIGANTIC_POKEDOLL_SHINY_ARBOLIVA_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_ARBOLIVA, () -> BlockEntityType.Builder.of(PokedollGiganticShinyArbolivaBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_ARBOLIVA.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticBlastoiseBlockEntity>> GIGANTIC_POKEDOLL_BLASTOISE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_BLASTOISE, () -> BlockEntityType.Builder.of(PokedollGiganticBlastoiseBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_BLASTOISE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyBlastoiseBlockEntity>> GIGANTIC_POKEDOLL_SHINY_BLASTOISE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_BLASTOISE, () -> BlockEntityType.Builder.of(PokedollGiganticShinyBlastoiseBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_BLASTOISE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticBulbasaurBlockEntity>> GIGANTIC_POKEDOLL_BULBASAUR_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_BULBASAUR, () -> BlockEntityType.Builder.of(PokedollGiganticBulbasaurBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_BULBASAUR.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticBulbasaurPosedBlockEntity>> GIGANTIC_POKEDOLL_BULBASAUR_POSED_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_BULBASAUR_POSED, () -> BlockEntityType.Builder.of(PokedollGiganticBulbasaurPosedBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_BULBASAUR_POSED.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyBulbasaurBlockEntity>> GIGANTIC_POKEDOLL_SHINY_BULBASAUR_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_BULBASAUR, () -> BlockEntityType.Builder.of(PokedollGiganticShinyBulbasaurBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_BULBASAUR.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyBulbasaurPosedBlockEntity>> GIGANTIC_POKEDOLL_SHINY_BULBASAUR_POSED_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_BULBASAUR_POSED, () -> BlockEntityType.Builder.of(PokedollGiganticShinyBulbasaurPosedBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_BULBASAUR_POSED.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticCalyrexBlockEntity>> GIGANTIC_POKEDOLL_CALYREX_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_CALYREX, () -> BlockEntityType.Builder.of(PokedollGiganticCalyrexBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_CALYREX.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyCalyrexBlockEntity>> GIGANTIC_POKEDOLL_SHINY_CALYREX_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_CALYREX, () -> BlockEntityType.Builder.of(PokedollGiganticShinyCalyrexBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_CALYREX.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticCalyrexAnimatedBlockEntity>> GIGANTIC_POKEDOLL_CALYREX_ANIMATED_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_CALYREX_ANIMATED, () -> BlockEntityType.Builder.of(PokedollGiganticCalyrexAnimatedBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_CALYREX_ANIMATED.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyCalyrexAnimatedBlockEntity>> GIGANTIC_POKEDOLL_SHINY_CALYREX_ANIMATED_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_CALYREX_ANIMATED, () -> BlockEntityType.Builder.of(PokedollGiganticShinyCalyrexAnimatedBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_CALYREX_ANIMATED.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticCharmanderBlockEntity>> GIGANTIC_POKEDOLL_CHARMANDER_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_CHARMANDER, () -> BlockEntityType.Builder.of(PokedollGiganticCharmanderBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_CHARMANDER.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyCharmanderBlockEntity>> GIGANTIC_POKEDOLL_SHINY_CHARMANDER_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_CHARMANDER, () -> BlockEntityType.Builder.of(PokedollGiganticShinyCharmanderBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_CHARMANDER.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticDollivBlockEntity>> GIGANTIC_POKEDOLL_DOLLIV_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_DOLLIV, () -> BlockEntityType.Builder.of(PokedollGiganticDollivBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_DOLLIV.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyDollivBlockEntity>> GIGANTIC_POKEDOLL_SHINY_DOLLIV_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_DOLLIV, () -> BlockEntityType.Builder.of(PokedollGiganticShinyDollivBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_DOLLIV.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticFlaaffyBlockEntity>> GIGANTIC_POKEDOLL_FLAAFFY_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_FLAAFFY, () -> BlockEntityType.Builder.of(PokedollGiganticFlaaffyBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_FLAAFFY.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyFlaaffyBlockEntity>> GIGANTIC_POKEDOLL_SHINY_FLAAFFY_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_FLAAFFY, () -> BlockEntityType.Builder.of(PokedollGiganticShinyFlaaffyBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_FLAAFFY.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticFurretBlockEntity>> GIGANTIC_POKEDOLL_FURRET_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_FURRET, () -> BlockEntityType.Builder.of(PokedollGiganticFurretBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_FURRET.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyFurretBlockEntity>> GIGANTIC_POKEDOLL_SHINY_FURRET_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_FURRET, () -> BlockEntityType.Builder.of(PokedollGiganticShinyFurretBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_FURRET.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticHappinyBlockEntity>> GIGANTIC_POKEDOLL_HAPPINY_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_HAPPINY, () -> BlockEntityType.Builder.of(PokedollGiganticHappinyBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_HAPPINY.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyHappinyBlockEntity>> GIGANTIC_POKEDOLL_SHINY_HAPPINY_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_HAPPINY, () -> BlockEntityType.Builder.of(PokedollGiganticShinyHappinyBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_HAPPINY.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticIvysaurBlockEntity>> GIGANTIC_POKEDOLL_IVYSAUR_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_IVYSAUR, () -> BlockEntityType.Builder.of(PokedollGiganticIvysaurBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_IVYSAUR.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyIvysaurBlockEntity>> GIGANTIC_POKEDOLL_SHINY_IVYSAUR_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_IVYSAUR, () -> BlockEntityType.Builder.of(PokedollGiganticShinyIvysaurBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_IVYSAUR.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticLickitungBlockEntity>> GIGANTIC_POKEDOLL_LICKITUNG_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_LICKITUNG, () -> BlockEntityType.Builder.of(PokedollGiganticLickitungBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_LICKITUNG.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyLickitungBlockEntity>> GIGANTIC_POKEDOLL_SHINY_LICKITUNG_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_LICKITUNG, () -> BlockEntityType.Builder.of(PokedollGiganticShinyLickitungBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_LICKITUNG.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticMareepBlockEntity>> GIGANTIC_POKEDOLL_MAREEP_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_MAREEP, () -> BlockEntityType.Builder.of(PokedollGiganticMareepBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_MAREEP.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyMareepBlockEntity>> GIGANTIC_POKEDOLL_SHINY_MAREEP_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_MAREEP, () -> BlockEntityType.Builder.of(PokedollGiganticShinyMareepBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_MAREEP.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticMunchlaxBlockEntity>> GIGANTIC_POKEDOLL_MUNCHLAX_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_MUNCHLAX, () -> BlockEntityType.Builder.of(PokedollGiganticMunchlaxBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_MUNCHLAX.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyMunchlaxBlockEntity>> GIGANTIC_POKEDOLL_SHINY_MUNCHLAX_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_MUNCHLAX, () -> BlockEntityType.Builder.of(PokedollGiganticShinyMunchlaxBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_MUNCHLAX.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticQuagsireBlockEntity>> GIGANTIC_POKEDOLL_QUAGSIRE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_QUAGSIRE, () -> BlockEntityType.Builder.of(PokedollGiganticQuagsireBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_QUAGSIRE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyQuagsireBlockEntity>> GIGANTIC_POKEDOLL_SHINY_QUAGSIRE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_QUAGSIRE, () -> BlockEntityType.Builder.of(PokedollGiganticShinyQuagsireBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_QUAGSIRE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticRabscaBlockEntity>> GIGANTIC_POKEDOLL_RABSCA_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_RABSCA, () -> BlockEntityType.Builder.of(PokedollGiganticRabscaBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_RABSCA.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyRabscaBlockEntity>> GIGANTIC_POKEDOLL_SHINY_RABSCA_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_RABSCA, () -> BlockEntityType.Builder.of(PokedollGiganticShinyRabscaBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_RABSCA.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticRellorBlockEntity>> GIGANTIC_POKEDOLL_RELLOR_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_RELLOR, () -> BlockEntityType.Builder.of(PokedollGiganticRellorBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_RELLOR.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyRellorBlockEntity>> GIGANTIC_POKEDOLL_SHINY_RELLOR_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_RELLOR, () -> BlockEntityType.Builder.of(PokedollGiganticShinyRellorBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_RELLOR.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticSableyeBlockEntity>> GIGANTIC_POKEDOLL_SABLEYE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SABLEYE, () -> BlockEntityType.Builder.of(PokedollGiganticSableyeBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SABLEYE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinySableyeBlockEntity>> GIGANTIC_POKEDOLL_SHINY_SABLEYE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_SABLEYE, () -> BlockEntityType.Builder.of(PokedollGiganticShinySableyeBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_SABLEYE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticSentretBlockEntity>> GIGANTIC_POKEDOLL_SENTRET_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SENTRET, () -> BlockEntityType.Builder.of(PokedollGiganticSentretBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SENTRET.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinySentretBlockEntity>> GIGANTIC_POKEDOLL_SHINY_SENTRET_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_SENTRET, () -> BlockEntityType.Builder.of(PokedollGiganticShinySentretBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_SENTRET.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticSmolivBlockEntity>> GIGANTIC_POKEDOLL_SMOLIV_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SMOLIV, () -> BlockEntityType.Builder.of(PokedollGiganticSmolivBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SMOLIV.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinySmolivBlockEntity>> GIGANTIC_POKEDOLL_SHINY_SMOLIV_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_SMOLIV, () -> BlockEntityType.Builder.of(PokedollGiganticShinySmolivBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_SMOLIV.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticSnorlaxBlockEntity>> GIGANTIC_POKEDOLL_SNORLAX_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SNORLAX, () -> BlockEntityType.Builder.of(PokedollGiganticSnorlaxBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SNORLAX.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinySnorlaxBlockEntity>> GIGANTIC_POKEDOLL_SHINY_SNORLAX_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_SNORLAX, () -> BlockEntityType.Builder.of(PokedollGiganticShinySnorlaxBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_SNORLAX.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticSquirtleBlockEntity>> GIGANTIC_POKEDOLL_SQUIRTLE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SQUIRTLE, () -> BlockEntityType.Builder.of(PokedollGiganticSquirtleBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SQUIRTLE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinySquirtleBlockEntity>> GIGANTIC_POKEDOLL_SHINY_SQUIRTLE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_SQUIRTLE, () -> BlockEntityType.Builder.of(PokedollGiganticShinySquirtleBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_SQUIRTLE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticSwinubBlockEntity>> GIGANTIC_POKEDOLL_SWINUB_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SWINUB, () -> BlockEntityType.Builder.of(PokedollGiganticSwinubBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SWINUB.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinySwinubBlockEntity>> GIGANTIC_POKEDOLL_SHINY_SWINUB_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_SWINUB, () -> BlockEntityType.Builder.of(PokedollGiganticShinySwinubBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_SWINUB.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticVenusaurBlockEntity>> GIGANTIC_POKEDOLL_VENUSAUR_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_VENUSAUR, () -> BlockEntityType.Builder.of(PokedollGiganticVenusaurBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_VENUSAUR.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyVenusaurBlockEntity>> GIGANTIC_POKEDOLL_SHINY_VENUSAUR_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_VENUSAUR, () -> BlockEntityType.Builder.of(PokedollGiganticShinyVenusaurBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_VENUSAUR.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticWartortleBlockEntity>> GIGANTIC_POKEDOLL_WARTORTLE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_WARTORTLE, () -> BlockEntityType.Builder.of(PokedollGiganticWartortleBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_WARTORTLE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyWartortleBlockEntity>> GIGANTIC_POKEDOLL_SHINY_WARTORTLE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_WARTORTLE, () -> BlockEntityType.Builder.of(PokedollGiganticShinyWartortleBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_WARTORTLE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticWashingMachineBlockEntity>> GIGANTIC_POKEDOLL_WASHING_MACHINE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_WASHING_MACHINE, () -> BlockEntityType.Builder.of(PokedollGiganticWashingMachineBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_WASHING_MACHINE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticWooperBlockEntity>> GIGANTIC_POKEDOLL_WOOPER_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_WOOPER, () -> BlockEntityType.Builder.of(PokedollGiganticWooperBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_WOOPER.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyWooperBlockEntity>> GIGANTIC_POKEDOLL_SHINY_WOOPER_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_WOOPER, () -> BlockEntityType.Builder.of(PokedollGiganticShinyWooperBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_WOOPER.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGastlyBlockEntity>> POKEDOLL_GASTLY_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_GASTLY, () -> BlockEntityType.Builder.of(PokedollGastlyBlockEntity::new, ModBlocks.POKEDOLL_GASTLY.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyGastlyBlockEntity>> POKEDOLL_SHINY_GASTLY_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_GASTLY, () -> BlockEntityType.Builder.of(PokedollShinyGastlyBlockEntity::new, ModBlocks.POKEDOLL_SHINY_GASTLY.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGengarBlockEntity>> POKEDOLL_GENGAR_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_GENGAR, () -> BlockEntityType.Builder.of(PokedollGengarBlockEntity::new, ModBlocks.POKEDOLL_GENGAR.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyGengarBlockEntity>> POKEDOLL_SHINY_GENGAR_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_GENGAR, () -> BlockEntityType.Builder.of(PokedollShinyGengarBlockEntity::new, ModBlocks.POKEDOLL_SHINY_GENGAR.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollDrifloonBlockEntity>> POKEDOLL_DRIFLOON_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_DRIFLOON, () -> BlockEntityType.Builder.of(PokedollDrifloonBlockEntity::new, ModBlocks.POKEDOLL_DRIFLOON.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyDrifloonBlockEntity>> POKEDOLL_SHINY_DRIFLOON_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_DRIFLOON, () -> BlockEntityType.Builder.of(PokedollShinyDrifloonBlockEntity::new, ModBlocks.POKEDOLL_SHINY_DRIFLOON.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollRookideeBlockEntity>> POKEDOLL_ROOKIDEE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_ROOKIDEE, () -> BlockEntityType.Builder.of(PokedollRookideeBlockEntity::new, ModBlocks.POKEDOLL_ROOKIDEE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyRookideeBlockEntity>> POKEDOLL_SHINY_ROOKIDEE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_ROOKIDEE, () -> BlockEntityType.Builder.of(PokedollShinyRookideeBlockEntity::new, ModBlocks.POKEDOLL_SHINY_ROOKIDEE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollCorvisquireBlockEntity>> POKEDOLL_CORVISQUIRE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_CORVISQUIRE, () -> BlockEntityType.Builder.of(PokedollCorvisquireBlockEntity::new, ModBlocks.POKEDOLL_CORVISQUIRE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyCorvisquireBlockEntity>> POKEDOLL_SHINY_CORVISQUIRE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_CORVISQUIRE, () -> BlockEntityType.Builder.of(PokedollShinyCorvisquireBlockEntity::new, ModBlocks.POKEDOLL_SHINY_CORVISQUIRE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollCorviknightBlockEntity>> POKEDOLL_CORVIKNIGHT_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_CORVIKNIGHT, () -> BlockEntityType.Builder.of(PokedollCorviknightBlockEntity::new, ModBlocks.POKEDOLL_CORVIKNIGHT.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyCorviknightBlockEntity>> POKEDOLL_SHINY_CORVIKNIGHT_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_CORVIKNIGHT, () -> BlockEntityType.Builder.of(PokedollShinyCorviknightBlockEntity::new, ModBlocks.POKEDOLL_SHINY_CORVIKNIGHT.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollStonjournerBlockEntity>> POKEDOLL_STONJOURNER_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_STONJOURNER, () -> BlockEntityType.Builder.of(PokedollStonjournerBlockEntity::new, ModBlocks.POKEDOLL_STONJOURNER.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyStonjournerBlockEntity>> POKEDOLL_SHINY_STONJOURNER_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_STONJOURNER, () -> BlockEntityType.Builder.of(PokedollShinyStonjournerBlockEntity::new, ModBlocks.POKEDOLL_SHINY_STONJOURNER.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticCorviknightBlockEntity>> GIGANTIC_POKEDOLL_CORVIKNIGHT_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_CORVIKNIGHT, () -> BlockEntityType.Builder.of(PokedollGiganticCorviknightBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_CORVIKNIGHT.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyCorviknightBlockEntity>> GIGANTIC_POKEDOLL_SHINY_CORVIKNIGHT_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_CORVIKNIGHT, () -> BlockEntityType.Builder.of(PokedollGiganticShinyCorviknightBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_CORVIKNIGHT.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticCorvisquireBlockEntity>> GIGANTIC_POKEDOLL_CORVISQUIRE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_CORVISQUIRE, () -> BlockEntityType.Builder.of(PokedollGiganticCorvisquireBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_CORVISQUIRE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyCorvisquireBlockEntity>> GIGANTIC_POKEDOLL_SHINY_CORVISQUIRE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_CORVISQUIRE, () -> BlockEntityType.Builder.of(PokedollGiganticShinyCorvisquireBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_CORVISQUIRE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticDrifloonBlockEntity>> GIGANTIC_POKEDOLL_DRIFLOON_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_DRIFLOON, () -> BlockEntityType.Builder.of(PokedollGiganticDrifloonBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_DRIFLOON.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyDrifloonBlockEntity>> GIGANTIC_POKEDOLL_SHINY_DRIFLOON_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_DRIFLOON, () -> BlockEntityType.Builder.of(PokedollGiganticShinyDrifloonBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_DRIFLOON.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticGastlyBlockEntity>> GIGANTIC_POKEDOLL_GASTLY_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_GASTLY, () -> BlockEntityType.Builder.of(PokedollGiganticGastlyBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_GASTLY.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyGastlyBlockEntity>> GIGANTIC_POKEDOLL_SHINY_GASTLY_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_GASTLY, () -> BlockEntityType.Builder.of(PokedollGiganticShinyGastlyBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_GASTLY.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticGengarBlockEntity>> GIGANTIC_POKEDOLL_GENGAR_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_GENGAR, () -> BlockEntityType.Builder.of(PokedollGiganticGengarBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_GENGAR.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyGengarBlockEntity>> GIGANTIC_POKEDOLL_SHINY_GENGAR_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_GENGAR, () -> BlockEntityType.Builder.of(PokedollGiganticShinyGengarBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_GENGAR.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticRookideeBlockEntity>> GIGANTIC_POKEDOLL_ROOKIDEE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_ROOKIDEE, () -> BlockEntityType.Builder.of(PokedollGiganticRookideeBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_ROOKIDEE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyRookideeBlockEntity>> GIGANTIC_POKEDOLL_SHINY_ROOKIDEE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_ROOKIDEE, () -> BlockEntityType.Builder.of(PokedollGiganticShinyRookideeBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_ROOKIDEE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticStonjournerBlockEntity>> GIGANTIC_POKEDOLL_STONJOURNER_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_STONJOURNER, () -> BlockEntityType.Builder.of(PokedollGiganticStonjournerBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_STONJOURNER.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyStonjournerBlockEntity>> GIGANTIC_POKEDOLL_SHINY_STONJOURNER_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_STONJOURNER, () -> BlockEntityType.Builder.of(PokedollGiganticShinyStonjournerBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_STONJOURNER.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollEeveeBlockEntity>> POKEDOLL_EEVEE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_EEVEE, () -> BlockEntityType.Builder.of(PokedollEeveeBlockEntity::new, ModBlocks.POKEDOLL_EEVEE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyEeveeBlockEntity>> POKEDOLL_SHINY_EEVEE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_EEVEE, () -> BlockEntityType.Builder.of(PokedollShinyEeveeBlockEntity::new, ModBlocks.POKEDOLL_SHINY_EEVEE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollSandygastBlockEntity>> POKEDOLL_SANDYGAST_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SANDYGAST, () -> BlockEntityType.Builder.of(PokedollSandygastBlockEntity::new, ModBlocks.POKEDOLL_SANDYGAST.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinySandygastBlockEntity>> POKEDOLL_SHINY_SANDYGAST_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_SANDYGAST, () -> BlockEntityType.Builder.of(PokedollShinySandygastBlockEntity::new, ModBlocks.POKEDOLL_SHINY_SANDYGAST.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollPalossandBlockEntity>> POKEDOLL_PALOSSAND_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_PALOSSAND, () -> BlockEntityType.Builder.of(PokedollPalossandBlockEntity::new, ModBlocks.POKEDOLL_PALOSSAND.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyPalossandBlockEntity>> POKEDOLL_SHINY_PALOSSAND_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_PALOSSAND, () -> BlockEntityType.Builder.of(PokedollShinyPalossandBlockEntity::new, ModBlocks.POKEDOLL_SHINY_PALOSSAND.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGholdengoBlockEntity>> POKEDOLL_GHOLDENGO_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_GHOLDENGO, () -> BlockEntityType.Builder.of(PokedollGholdengoBlockEntity::new, ModBlocks.POKEDOLL_GHOLDENGO.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyGholdengoBlockEntity>> POKEDOLL_SHINY_GHOLDENGO_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_GHOLDENGO, () -> BlockEntityType.Builder.of(PokedollShinyGholdengoBlockEntity::new, ModBlocks.POKEDOLL_SHINY_GHOLDENGO.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollNetheriteGholdengoBlockEntity>> POKEDOLL_NETHERITE_GHOLDENGO_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_NETHERITE_GHOLDENGO, () -> BlockEntityType.Builder.of(PokedollNetheriteGholdengoBlockEntity::new, ModBlocks.POKEDOLL_NETHERITE_GHOLDENGO.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyNetheriteGholdengoBlockEntity>> POKEDOLL_SHINY_NETHERITE_GHOLDENGO_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_NETHERITE_GHOLDENGO, () -> BlockEntityType.Builder.of(PokedollShinyNetheriteGholdengoBlockEntity::new, ModBlocks.POKEDOLL_SHINY_NETHERITE_GHOLDENGO.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticEeveeBlockEntity>> GIGANTIC_POKEDOLL_EEVEE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_EEVEE, () -> BlockEntityType.Builder.of(PokedollGiganticEeveeBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_EEVEE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyEeveeBlockEntity>> GIGANTIC_POKEDOLL_SHINY_EEVEE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_EEVEE, () -> BlockEntityType.Builder.of(PokedollGiganticShinyEeveeBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_EEVEE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticGholdengoBlockEntity>> GIGANTIC_POKEDOLL_GHOLDENGO_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_GHOLDENGO, () -> BlockEntityType.Builder.of(PokedollGiganticGholdengoBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_GHOLDENGO.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyGholdengoBlockEntity>> GIGANTIC_POKEDOLL_SHINY_GHOLDENGO_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_GHOLDENGO, () -> BlockEntityType.Builder.of(PokedollGiganticShinyGholdengoBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_GHOLDENGO.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticNetheriteGholdengoBlockEntity>> GIGANTIC_POKEDOLL_NETHERITE_GHOLDENGO_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_NETHERITE_GHOLDENGO, () -> BlockEntityType.Builder.of(PokedollGiganticNetheriteGholdengoBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_NETHERITE_GHOLDENGO.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyNetheriteGholdengoBlockEntity>> GIGANTIC_POKEDOLL_SHINY_NETHERITE_GHOLDENGO_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_NETHERITE_GHOLDENGO, () -> BlockEntityType.Builder.of(PokedollGiganticShinyNetheriteGholdengoBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_NETHERITE_GHOLDENGO.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticPalossandBlockEntity>> GIGANTIC_POKEDOLL_PALOSSAND_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_PALOSSAND, () -> BlockEntityType.Builder.of(PokedollGiganticPalossandBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_PALOSSAND.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyPalossandBlockEntity>> GIGANTIC_POKEDOLL_SHINY_PALOSSAND_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_PALOSSAND, () -> BlockEntityType.Builder.of(PokedollGiganticShinyPalossandBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_PALOSSAND.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticSandygastBlockEntity>> GIGANTIC_POKEDOLL_SANDYGAST_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SANDYGAST, () -> BlockEntityType.Builder.of(PokedollGiganticSandygastBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SANDYGAST.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinySandygastBlockEntity>> GIGANTIC_POKEDOLL_SHINY_SANDYGAST_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_SANDYGAST, () -> BlockEntityType.Builder.of(PokedollGiganticShinySandygastBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_SANDYGAST.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShellderBlockEntity>> POKEDOLL_SHELLDER_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHELLDER, () -> BlockEntityType.Builder.of(PokedollShellderBlockEntity::new, ModBlocks.POKEDOLL_SHELLDER.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyShellderBlockEntity>> POKEDOLL_SHINY_SHELLDER_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_SHELLDER, () -> BlockEntityType.Builder.of(PokedollShinyShellderBlockEntity::new, ModBlocks.POKEDOLL_SHINY_SHELLDER.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollCloysterBlockEntity>> POKEDOLL_CLOYSTER_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_CLOYSTER, () -> BlockEntityType.Builder.of(PokedollCloysterBlockEntity::new, ModBlocks.POKEDOLL_CLOYSTER.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyCloysterBlockEntity>> POKEDOLL_SHINY_CLOYSTER_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_CLOYSTER, () -> BlockEntityType.Builder.of(PokedollShinyCloysterBlockEntity::new, ModBlocks.POKEDOLL_SHINY_CLOYSTER.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollWailmerBlockEntity>> POKEDOLL_WAILMER_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_WAILMER, () -> BlockEntityType.Builder.of(PokedollWailmerBlockEntity::new, ModBlocks.POKEDOLL_WAILMER.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyWailmerBlockEntity>> POKEDOLL_SHINY_WAILMER_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_WAILMER, () -> BlockEntityType.Builder.of(PokedollShinyWailmerBlockEntity::new, ModBlocks.POKEDOLL_SHINY_WAILMER.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollWailordBlockEntity>> POKEDOLL_WAILORD_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_WAILORD, () -> BlockEntityType.Builder.of(PokedollWailordBlockEntity::new, ModBlocks.POKEDOLL_WAILORD.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyWailordBlockEntity>> POKEDOLL_SHINY_WAILORD_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_WAILORD, () -> BlockEntityType.Builder.of(PokedollShinyWailordBlockEntity::new, ModBlocks.POKEDOLL_SHINY_WAILORD.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollTropiusBlockEntity>> POKEDOLL_TROPIUS_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_TROPIUS, () -> BlockEntityType.Builder.of(PokedollTropiusBlockEntity::new, ModBlocks.POKEDOLL_TROPIUS.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyTropiusBlockEntity>> POKEDOLL_SHINY_TROPIUS_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_TROPIUS, () -> BlockEntityType.Builder.of(PokedollShinyTropiusBlockEntity::new, ModBlocks.POKEDOLL_SHINY_TROPIUS.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollKyogreBlockEntity>> POKEDOLL_KYOGRE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_KYOGRE, () -> BlockEntityType.Builder.of(PokedollKyogreBlockEntity::new, ModBlocks.POKEDOLL_KYOGRE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyKyogreBlockEntity>> POKEDOLL_SHINY_KYOGRE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_KYOGRE, () -> BlockEntityType.Builder.of(PokedollShinyKyogreBlockEntity::new, ModBlocks.POKEDOLL_SHINY_KYOGRE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticCloysterBlockEntity>> GIGANTIC_POKEDOLL_CLOYSTER_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_CLOYSTER, () -> BlockEntityType.Builder.of(PokedollGiganticCloysterBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_CLOYSTER.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyCloysterBlockEntity>> GIGANTIC_POKEDOLL_SHINY_CLOYSTER_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_CLOYSTER, () -> BlockEntityType.Builder.of(PokedollGiganticShinyCloysterBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_CLOYSTER.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticKyogreBlockEntity>> GIGANTIC_POKEDOLL_KYOGRE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_KYOGRE, () -> BlockEntityType.Builder.of(PokedollGiganticKyogreBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_KYOGRE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyKyogreBlockEntity>> GIGANTIC_POKEDOLL_SHINY_KYOGRE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_KYOGRE, () -> BlockEntityType.Builder.of(PokedollGiganticShinyKyogreBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_KYOGRE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShellderBlockEntity>> GIGANTIC_POKEDOLL_SHELLDER_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHELLDER, () -> BlockEntityType.Builder.of(PokedollGiganticShellderBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHELLDER.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyShellderBlockEntity>> GIGANTIC_POKEDOLL_SHINY_SHELLDER_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_SHELLDER, () -> BlockEntityType.Builder.of(PokedollGiganticShinyShellderBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_SHELLDER.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticTropiusBlockEntity>> GIGANTIC_POKEDOLL_TROPIUS_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_TROPIUS, () -> BlockEntityType.Builder.of(PokedollGiganticTropiusBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_TROPIUS.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyTropiusBlockEntity>> GIGANTIC_POKEDOLL_SHINY_TROPIUS_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_TROPIUS, () -> BlockEntityType.Builder.of(PokedollGiganticShinyTropiusBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_TROPIUS.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticWailmerBlockEntity>> GIGANTIC_POKEDOLL_WAILMER_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_WAILMER, () -> BlockEntityType.Builder.of(PokedollGiganticWailmerBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_WAILMER.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyWailmerBlockEntity>> GIGANTIC_POKEDOLL_SHINY_WAILMER_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_WAILMER, () -> BlockEntityType.Builder.of(PokedollGiganticShinyWailmerBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_WAILMER.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticWailordBlockEntity>> GIGANTIC_POKEDOLL_WAILORD_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_WAILORD, () -> BlockEntityType.Builder.of(PokedollGiganticWailordBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_WAILORD.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyWailordBlockEntity>> GIGANTIC_POKEDOLL_SHINY_WAILORD_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_WAILORD, () -> BlockEntityType.Builder.of(PokedollGiganticShinyWailordBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_WAILORD.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticMarshadowBlockEntity>> GIGANTIC_POKEDOLL_MARSHADOW_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_MARSHADOW, () -> BlockEntityType.Builder.of(PokedollGiganticMarshadowBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_MARSHADOW.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyMarshadowBlockEntity>> GIGANTIC_POKEDOLL_SHINY_MARSHADOW_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_MARSHADOW, () -> BlockEntityType.Builder.of(PokedollGiganticShinyMarshadowBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_MARSHADOW.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticMarshadowZenithBlockEntity>> GIGANTIC_POKEDOLL_MARSHADOW_ZENITH_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_MARSHADOW_ZENITH, () -> BlockEntityType.Builder.of(PokedollGiganticMarshadowZenithBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_MARSHADOW_ZENITH.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyMarshadowZenithBlockEntity>> GIGANTIC_POKEDOLL_SHINY_MARSHADOW_ZENITH_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_MARSHADOW_ZENITH, () -> BlockEntityType.Builder.of(PokedollGiganticShinyMarshadowZenithBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_MARSHADOW_ZENITH.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticPhantumpBlockEntity>> GIGANTIC_POKEDOLL_PHANTUMP_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_PHANTUMP, () -> BlockEntityType.Builder.of(PokedollGiganticPhantumpBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_PHANTUMP.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyPhantumpBlockEntity>> GIGANTIC_POKEDOLL_SHINY_PHANTUMP_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_PHANTUMP, () -> BlockEntityType.Builder.of(PokedollGiganticShinyPhantumpBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_PHANTUMP.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticPumpkabooBlockEntity>> GIGANTIC_POKEDOLL_PUMPKABOO_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_PUMPKABOO, () -> BlockEntityType.Builder.of(PokedollGiganticPumpkabooBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_PUMPKABOO.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyPumpkabooBlockEntity>> GIGANTIC_POKEDOLL_SHINY_PUMPKABOO_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_PUMPKABOO, () -> BlockEntityType.Builder.of(PokedollGiganticShinyPumpkabooBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_PUMPKABOO.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticTrevenantBlockEntity>> GIGANTIC_POKEDOLL_TREVENANT_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_TREVENANT, () -> BlockEntityType.Builder.of(PokedollGiganticTrevenantBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_TREVENANT.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyTrevenantBlockEntity>> GIGANTIC_POKEDOLL_SHINY_TREVENANT_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_TREVENANT, () -> BlockEntityType.Builder.of(PokedollGiganticShinyTrevenantBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_TREVENANT.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticBellossomBlockEntity>> GIGANTIC_POKEDOLL_BELLOSSOM_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_BELLOSSOM, () -> BlockEntityType.Builder.of(PokedollGiganticBellossomBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_BELLOSSOM.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyBellossomBlockEntity>> GIGANTIC_POKEDOLL_SHINY_BELLOSSOM_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_BELLOSSOM, () -> BlockEntityType.Builder.of(PokedollGiganticShinyBellossomBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_BELLOSSOM.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticMimikyuBlockEntity>> GIGANTIC_POKEDOLL_MIMIKYU_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_MIMIKYU, () -> BlockEntityType.Builder.of(PokedollGiganticMimikyuBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_MIMIKYU.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyMimikyuBlockEntity>> GIGANTIC_POKEDOLL_SHINY_MIMIKYU_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_MIMIKYU, () -> BlockEntityType.Builder.of(PokedollGiganticShinyMimikyuBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_MIMIKYU.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticRowletBlockEntity>> GIGANTIC_POKEDOLL_ROWLET_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_ROWLET, () -> BlockEntityType.Builder.of(PokedollGiganticRowletBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_ROWLET.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyRowletBlockEntity>> GIGANTIC_POKEDOLL_SHINY_ROWLET_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_ROWLET, () -> BlockEntityType.Builder.of(PokedollGiganticShinyRowletBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_ROWLET.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticBearticBlockEntity>> GIGANTIC_POKEDOLL_BEARTIC_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_BEARTIC, () -> BlockEntityType.Builder.of(PokedollGiganticBearticBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_BEARTIC.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyBearticBlockEntity>> GIGANTIC_POKEDOLL_SHINY_BEARTIC_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_BEARTIC, () -> BlockEntityType.Builder.of(PokedollGiganticShinyBearticBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_BEARTIC.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticCetoddleBlockEntity>> GIGANTIC_POKEDOLL_CETODDLE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_CETODDLE, () -> BlockEntityType.Builder.of(PokedollGiganticCetoddleBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_CETODDLE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyCetoddleBlockEntity>> GIGANTIC_POKEDOLL_SHINY_CETODDLE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_CETODDLE, () -> BlockEntityType.Builder.of(PokedollGiganticShinyCetoddleBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_CETODDLE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticCubchooBlockEntity>> GIGANTIC_POKEDOLL_CUBCHOO_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_CUBCHOO, () -> BlockEntityType.Builder.of(PokedollGiganticCubchooBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_CUBCHOO.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyCubchooBlockEntity>> GIGANTIC_POKEDOLL_SHINY_CUBCHOO_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_CUBCHOO, () -> BlockEntityType.Builder.of(PokedollGiganticShinyCubchooBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_CUBCHOO.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticAnimatedCubchooBlockEntity>> GIGANTIC_POKEDOLL_ANIMATED_CUBCHOO_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_ANIMATED_CUBCHOO, () -> BlockEntityType.Builder.of(PokedollGiganticAnimatedCubchooBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_CUBCHOO_ANIMATED.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyAnimatedCubchooBlockEntity>> GIGANTIC_POKEDOLL_SHINY_ANIMATED_CUBCHOO_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_ANIMATED_CUBCHOO, () -> BlockEntityType.Builder.of(PokedollGiganticShinyAnimatedCubchooBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_CUBCHOO_ANIMATED.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticDelibirdBlockEntity>> GIGANTIC_POKEDOLL_DELIBIRD_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_DELIBIRD, () -> BlockEntityType.Builder.of(PokedollGiganticDelibirdBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_DELIBIRD.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyDelibirdBlockEntity>> GIGANTIC_POKEDOLL_SHINY_DELIBIRD_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_DELIBIRD, () -> BlockEntityType.Builder.of(PokedollGiganticShinyDelibirdBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_DELIBIRD.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticEiscueBlockEntity>> GIGANTIC_POKEDOLL_EISCUE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_EISCUE, () -> BlockEntityType.Builder.of(PokedollGiganticEiscueBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_EISCUE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyEiscueBlockEntity>> GIGANTIC_POKEDOLL_SHINY_EISCUE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_EISCUE, () -> BlockEntityType.Builder.of(PokedollGiganticShinyEiscueBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_EISCUE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticFrigibaxBlockEntity>> GIGANTIC_POKEDOLL_FRIGIBAX_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_FRIGIBAX, () -> BlockEntityType.Builder.of(PokedollGiganticFrigibaxBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_FRIGIBAX.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyFrigibaxBlockEntity>> GIGANTIC_POKEDOLL_SHINY_FRIGIBAX_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_FRIGIBAX, () -> BlockEntityType.Builder.of(PokedollGiganticShinyFrigibaxBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_FRIGIBAX.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticFroslassBlockEntity>> GIGANTIC_POKEDOLL_FROSLASS_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_FROSLASS, () -> BlockEntityType.Builder.of(PokedollGiganticFroslassBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_FROSLASS.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyFroslassBlockEntity>> GIGANTIC_POKEDOLL_SHINY_FROSLASS_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_FROSLASS, () -> BlockEntityType.Builder.of(PokedollGiganticShinyFroslassBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_FROSLASS.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticGlalieBlockEntity>> GIGANTIC_POKEDOLL_GLALIE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_GLALIE, () -> BlockEntityType.Builder.of(PokedollGiganticGlalieBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_GLALIE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyGlalieBlockEntity>> GIGANTIC_POKEDOLL_SHINY_GLALIE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_GLALIE, () -> BlockEntityType.Builder.of(PokedollGiganticShinyGlalieBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_GLALIE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticHeadpileBlockEntity>> GIGANTIC_EISCUE_HEAD_PILE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_EISCUE_HEAD_PILE, () -> BlockEntityType.Builder.of(PokedollGiganticHeadpileBlockEntity::new, ModBlocks.GIGANTIC_EISCUE_HEAD_PILE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyHeadpileBlockEntity>> GIGANTIC_SHINY_EISCUE_HEAD_PILE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_EISCUE_SHINY_HEAD_PILE, () -> BlockEntityType.Builder.of(PokedollGiganticShinyHeadpileBlockEntity::new, ModBlocks.GIGANTIC_EISCUE_SHINY_HEAD_PILE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticLuvdiscBlockEntity>> GIGANTIC_POKEDOLL_LUVDISC_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_LUVDISC, () -> BlockEntityType.Builder.of(PokedollGiganticLuvdiscBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_LUVDISC.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyLuvdiscBlockEntity>> GIGANTIC_POKEDOLL_SHINY_LUVDISC_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_LUVDISC, () -> BlockEntityType.Builder.of(PokedollGiganticShinyLuvdiscBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_LUVDISC.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticNoiceBlockEntity>> GIGANTIC_POKEDOLL_NOICE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_EISCUE_NOICE, () -> BlockEntityType.Builder.of(PokedollGiganticNoiceBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_EISCUE_NOICE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyNoiceBlockEntity>> GIGANTIC_POKEDOLL_SHINY_NOICE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_EISCUE_NOICE, () -> BlockEntityType.Builder.of(PokedollGiganticShinyNoiceBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_EISCUE_NOICE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticPiloswineBlockEntity>> GIGANTIC_POKEDOLL_PILOSWINE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_PILOSWINE, () -> BlockEntityType.Builder.of(PokedollGiganticPiloswineBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_PILOSWINE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyPiloswineBlockEntity>> GIGANTIC_POKEDOLL_SHINY_PILOSWINE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_PILOSWINE, () -> BlockEntityType.Builder.of(PokedollGiganticShinyPiloswineBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_PILOSWINE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticRioluBlockEntity>> GIGANTIC_POKEDOLL_RIOLU_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_RIOLU, () -> BlockEntityType.Builder.of(PokedollGiganticRioluBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_RIOLU.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyRioluBlockEntity>> GIGANTIC_POKEDOLL_SHINY_RIOLU_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_RIOLU, () -> BlockEntityType.Builder.of(PokedollGiganticShinyRioluBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_RIOLU.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticSnoruntBlockEntity>> GIGANTIC_POKEDOLL_SNORUNT_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SNORUNT, () -> BlockEntityType.Builder.of(PokedollGiganticSnoruntBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SNORUNT.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinySnoruntBlockEntity>> GIGANTIC_POKEDOLL_SHINY_SNORUNT_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_SNORUNT, () -> BlockEntityType.Builder.of(PokedollGiganticShinySnoruntBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_SNORUNT.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticSnoruntFamilyBlockEntity>> GIGANTIC_POKEDOLL_SNORUNT_FAMILY_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SNORUNT_FAMILY, () -> BlockEntityType.Builder.of(PokedollGiganticSnoruntFamilyBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SNORUNT_FAMILY.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinySnoruntFamilyBlockEntity>> GIGANTIC_POKEDOLL_SHINY_SNORUNT_FAMILY_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_SNORUNT_FAMILY, () -> BlockEntityType.Builder.of(PokedollGiganticShinySnoruntFamilyBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_SNORUNT_FAMILY.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticSphealBlockEntity>> GIGANTIC_POKEDOLL_SPHEAL_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SPHEAL, () -> BlockEntityType.Builder.of(PokedollGiganticSphealBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SPHEAL.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinySphealBlockEntity>> GIGANTIC_POKEDOLL_SHINY_SPHEAL_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_SPHEAL, () -> BlockEntityType.Builder.of(PokedollGiganticShinySphealBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_SPHEAL.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticTreeckoBlockEntity>> GIGANTIC_POKEDOLL_TREECKO_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_TREECKO, () -> BlockEntityType.Builder.of(PokedollGiganticTreeckoBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_TREECKO.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticShinyTreeckoBlockEntity>> GIGANTIC_POKEDOLL_SHINY_TREECKO_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SHINY_TREECKO, () -> BlockEntityType.Builder.of(PokedollGiganticShinyTreeckoBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SHINY_TREECKO.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGiganticSkibidiMewletBlockEntity>> GIGANTIC_POKEDOLL_SKIBIDI_MEWLET_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.GIGANTIC_POKEDOLL_SKIBIDI_MEWLET, () -> BlockEntityType.Builder.of(PokedollGiganticSkibidiMewletBlockEntity::new, ModBlocks.GIGANTIC_POKEDOLL_SKIBIDI_MEWLET.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollPhantumpBlockEntity>> POKEDOLL_PHANTUMP_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_PHANTUMP, () -> BlockEntityType.Builder.of(PokedollPhantumpBlockEntity::new, ModBlocks.POKEDOLL_PHANTUMP.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyPhantumpBlockEntity>> POKEDOLL_SHINY_PHANTUMP_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_PHANTUMP, () -> BlockEntityType.Builder.of(PokedollShinyPhantumpBlockEntity::new, ModBlocks.POKEDOLL_SHINY_PHANTUMP.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollPumpkabooBlockEntity>> POKEDOLL_PUMPKABOO_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_PUMPKABOO, () -> BlockEntityType.Builder.of(PokedollPumpkabooBlockEntity::new, ModBlocks.POKEDOLL_PUMPKABOO.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyPumpkabooBlockEntity>> POKEDOLL_SHINY_PUMPKABOO_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_PUMPKABOO, () -> BlockEntityType.Builder.of(PokedollShinyPumpkabooBlockEntity::new, ModBlocks.POKEDOLL_SHINY_PUMPKABOO.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollTrevenantBlockEntity>> POKEDOLL_TREVENANT_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_TREVENANT, () -> BlockEntityType.Builder.of(PokedollTrevenantBlockEntity::new, ModBlocks.POKEDOLL_TREVENANT.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyTrevenantBlockEntity>> POKEDOLL_SHINY_TREVENANT_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_TREVENANT, () -> BlockEntityType.Builder.of(PokedollShinyTrevenantBlockEntity::new, ModBlocks.POKEDOLL_SHINY_TREVENANT.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollMarshadowBlockEntity>> POKEDOLL_MARSHADOW_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_MARSHADOW, () -> BlockEntityType.Builder.of(PokedollMarshadowBlockEntity::new, ModBlocks.POKEDOLL_MARSHADOW.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyMarshadowBlockEntity>> POKEDOLL_SHINY_MARSHADOW_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_MARSHADOW, () -> BlockEntityType.Builder.of(PokedollShinyMarshadowBlockEntity::new, ModBlocks.POKEDOLL_SHINY_MARSHADOW.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollMarshadowZenithBlockEntity>> POKEDOLL_MARSHADOW_ZENITH_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_MARSHADOW_ZENITH, () -> BlockEntityType.Builder.of(PokedollMarshadowZenithBlockEntity::new, ModBlocks.POKEDOLL_MARSHADOW_ZENITH.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyMarshadowZenithBlockEntity>> POKEDOLL_SHINY_MARSHADOW_ZENITH_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_MARSHADOW_ZENITH, () -> BlockEntityType.Builder.of(PokedollShinyMarshadowZenithBlockEntity::new, ModBlocks.POKEDOLL_SHINY_MARSHADOW_ZENITH.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollBellossomBlockEntity>> POKEDOLL_BELLOSSOM_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_BELLOSSOM, () -> BlockEntityType.Builder.of(PokedollBellossomBlockEntity::new, ModBlocks.POKEDOLL_BELLOSSOM.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyBellossomBlockEntity>> POKEDOLL_SHINY_BELLOSSOM_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_BELLOSSOM, () -> BlockEntityType.Builder.of(PokedollShinyBellossomBlockEntity::new, ModBlocks.POKEDOLL_SHINY_BELLOSSOM.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollRowletBlockEntity>> POKEDOLL_ROWLET_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_ROWLET, () -> BlockEntityType.Builder.of(PokedollRowletBlockEntity::new, ModBlocks.POKEDOLL_ROWLET.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyRowletBlockEntity>> POKEDOLL_SHINY_ROWLET_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_ROWLET, () -> BlockEntityType.Builder.of(PokedollShinyRowletBlockEntity::new, ModBlocks.POKEDOLL_SHINY_ROWLET.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollMimikyuBlockEntity>> POKEDOLL_MIMIKYU_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_MIMIKYU, () -> BlockEntityType.Builder.of(PokedollMimikyuBlockEntity::new, ModBlocks.POKEDOLL_MIMIKYU.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyMimikyuBlockEntity>> POKEDOLL_SHINY_MIMIKYU_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_MIMIKYU, () -> BlockEntityType.Builder.of(PokedollShinyMimikyuBlockEntity::new, ModBlocks.POKEDOLL_SHINY_MIMIKYU.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollPiloswineBlockEntity>> POKEDOLL_PILOSWINE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_PILOSWINE, () -> BlockEntityType.Builder.of(PokedollPiloswineBlockEntity::new, ModBlocks.POKEDOLL_PILOSWINE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyPiloswineBlockEntity>> POKEDOLL_SHINY_PILOSWINE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_PILOSWINE, () -> BlockEntityType.Builder.of(PokedollShinyPiloswineBlockEntity::new, ModBlocks.POKEDOLL_SHINY_PILOSWINE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollCubchooBlockEntity>> POKEDOLL_CUBCHOO_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_CUBCHOO, () -> BlockEntityType.Builder.of(PokedollCubchooBlockEntity::new, ModBlocks.POKEDOLL_CUBCHOO.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyCubchooBlockEntity>> POKEDOLL_SHINY_CUBCHOO_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_CUBCHOO, () -> BlockEntityType.Builder.of(PokedollShinyCubchooBlockEntity::new, ModBlocks.POKEDOLL_SHINY_CUBCHOO.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollBearticBlockEntity>> POKEDOLL_BEARTIC_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_BEARTIC, () -> BlockEntityType.Builder.of(PokedollBearticBlockEntity::new, ModBlocks.POKEDOLL_BEARTIC.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyBearticBlockEntity>> POKEDOLL_SHINY_BEARTIC_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_BEARTIC, () -> BlockEntityType.Builder.of(PokedollShinyBearticBlockEntity::new, ModBlocks.POKEDOLL_SHINY_BEARTIC.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollEiscueBlockEntity>> POKEDOLL_EISCUE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_EISCUE, () -> BlockEntityType.Builder.of(PokedollEiscueBlockEntity::new, ModBlocks.POKEDOLL_EISCUE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyEiscueBlockEntity>> POKEDOLL_SHINY_EISCUE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_EISCUE, () -> BlockEntityType.Builder.of(PokedollShinyEiscueBlockEntity::new, ModBlocks.POKEDOLL_SHINY_EISCUE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollNoiceBlockEntity>> POKEDOLL_EISCUE_NOICE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_EISCUE_NOICE, () -> BlockEntityType.Builder.of(PokedollNoiceBlockEntity::new, ModBlocks.POKEDOLL_NOICE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyNoiceBlockEntity>> POKEDOLL_SHINY_EISCUE_NOICE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_EISCUE_NOICE, () -> BlockEntityType.Builder.of(PokedollShinyNoiceBlockEntity::new, ModBlocks.POKEDOLL_SHINY_NOICE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<EiscueHeadpileBlockEntity>> EISCUE_HEAD_PILE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.EISCUE_HEAD_PILE, () -> BlockEntityType.Builder.of(EiscueHeadpileBlockEntity::new, ModBlocks.EISCUE_HEAD_PILE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollCetoddleBlockEntity>> POKEDOLL_CETODDLE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_CETODDLE, () -> BlockEntityType.Builder.of(PokedollCetoddleBlockEntity::new, ModBlocks.POKEDOLL_CETODDLE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyCetoddleBlockEntity>> POKEDOLL_SHINY_CETODDLE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_CETODDLE, () -> BlockEntityType.Builder.of(PokedollShinyCetoddleBlockEntity::new, ModBlocks.POKEDOLL_SHINY_CETODDLE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollLuvdiscCushionBlockEntity>> POKEDOLL_LUVDISC_CUSHION_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.LUVDISC_CUSHION, () -> BlockEntityType.Builder.of(PokedollLuvdiscCushionBlockEntity::new, ModBlocks.POKEDOLL_LUVDISC_CUSHION.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollDelibirdBlockEntity>> POKEDOLL_DELIBIRD_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_DELIBIRD, () -> BlockEntityType.Builder.of(PokedollDelibirdBlockEntity::new, ModBlocks.POKEDOLL_DELIBIRD.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyDelibirdBlockEntity>> POKEDOLL_SHINY_DELIBIRD_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_DELIBIRD, () -> BlockEntityType.Builder.of(PokedollShinyDelibirdBlockEntity::new, ModBlocks.POKEDOLL_SHINY_DELIBIRD.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollTreeckoBlockEntity>> POKEDOLL_TREECKO_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_TREECKO, () -> BlockEntityType.Builder.of(PokedollTreeckoBlockEntity::new, ModBlocks.POKEDOLL_TREECKO.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyTreeckoBlockEntity>> POKEDOLL_SHINY_TREECKO_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_TREECKO, () -> BlockEntityType.Builder.of(PokedollShinyTreeckoBlockEntity::new, ModBlocks.POKEDOLL_SHINY_TREECKO.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollSnoruntBlockEntity>> POKEDOLL_SNORUNT_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SNORUNT, () -> BlockEntityType.Builder.of(PokedollSnoruntBlockEntity::new, ModBlocks.POKEDOLL_SNORUNT.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinySnoruntBlockEntity>> POKEDOLL_SHINY_SNORUNT_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_SNORUNT, () -> BlockEntityType.Builder.of(PokedollShinySnoruntBlockEntity::new, ModBlocks.POKEDOLL_SHINY_SNORUNT.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollGlalieBlockEntity>> POKEDOLL_GLALIE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_GLALIE, () -> BlockEntityType.Builder.of(PokedollGlalieBlockEntity::new, ModBlocks.POKEDOLL_GLALIE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyGlalieBlockEntity>> POKEDOLL_SHINY_GLALIE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_GLALIE, () -> BlockEntityType.Builder.of(PokedollShinyGlalieBlockEntity::new, ModBlocks.POKEDOLL_SHINY_GLALIE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollSphealBlockEntity>> POKEDOLL_SPHEAL_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SPHEAL, () -> BlockEntityType.Builder.of(PokedollSphealBlockEntity::new, ModBlocks.POKEDOLL_SPHEAL.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinySphealBlockEntity>> POKEDOLL_SHINY_SPHEAL_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_SPHEAL, () -> BlockEntityType.Builder.of(PokedollShinySphealBlockEntity::new, ModBlocks.POKEDOLL_SHINY_SPHEAL.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollLuvdiscBlockEntity>> POKEDOLL_LUVDISC_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_LUVDISC, () -> BlockEntityType.Builder.of(PokedollLuvdiscBlockEntity::new, ModBlocks.POKEDOLL_LUVDISC.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyLuvdiscBlockEntity>> POKEDOLL_SHINY_LUVDISC_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_LUVDISC, () -> BlockEntityType.Builder.of(PokedollShinyLuvdiscBlockEntity::new, ModBlocks.POKEDOLL_SHINY_LUVDISC.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollRioluBlockEntity>> POKEDOLL_RIOLU_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_RIOLU, () -> BlockEntityType.Builder.of(PokedollRioluBlockEntity::new, ModBlocks.POKEDOLL_RIOLU.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyRioluBlockEntity>> POKEDOLL_SHINY_RIOLU_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_RIOLU, () -> BlockEntityType.Builder.of(PokedollShinyRioluBlockEntity::new, ModBlocks.POKEDOLL_SHINY_RIOLU.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollFroslassBlockEntity>> POKEDOLL_FROSLASS_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_FROSLASS, () -> BlockEntityType.Builder.of(PokedollFroslassBlockEntity::new, ModBlocks.POKEDOLL_FROSLASS.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyFroslassBlockEntity>> POKEDOLL_SHINY_FROSLASS_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_FROSLASS, () -> BlockEntityType.Builder.of(PokedollShinyFroslassBlockEntity::new, ModBlocks.POKEDOLL_SHINY_FROSLASS.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollFrigibaxBlockEntity>> POKEDOLL_FRIGIBAX_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_FRIGIBAX, () -> BlockEntityType.Builder.of(PokedollFrigibaxBlockEntity::new, ModBlocks.POKEDOLL_FRIGIBAX.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyFrigibaxBlockEntity>> POKEDOLL_SHINY_FRIGIBAX_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_FRIGIBAX, () -> BlockEntityType.Builder.of(PokedollShinyFrigibaxBlockEntity::new, ModBlocks.POKEDOLL_SHINY_FRIGIBAX.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollAnimatedCubchooBlockEntity>> POKEDOLL_ANIMATED_CUBCHOO_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_ANIMATED_CUBCHOO, () -> BlockEntityType.Builder.of(PokedollAnimatedCubchooBlockEntity::new, ModBlocks.POKEDOLL_ANIMATED_CUBCHOO.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinyAnimatedCubchooBlockEntity>> POKEDOLL_SHINY_ANIMATED_CUBCHOO_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_ANIMATED_CUBCHOO, () -> BlockEntityType.Builder.of(PokedollShinyAnimatedCubchooBlockEntity::new, ModBlocks.POKEDOLL_SHINY_ANIMATED_CUBCHOO.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollSnoruntFamilyBlockEntity>> POKEDOLL_SNORUNT_FAMILY_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SNORUNT_FAMILY, () -> BlockEntityType.Builder.of(PokedollSnoruntFamilyBlockEntity::new, ModBlocks.POKEDOLL_SNORUNT_FAMILY.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollShinySnoruntFamilyBlockEntity>> POKEDOLL_SHINY_SNORUNT_FAMILY_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SHINY_SNORUNT_FAMILY, () -> BlockEntityType.Builder.of(PokedollShinySnoruntFamilyBlockEntity::new, ModBlocks.POKEDOLL_SHINY_SNORUNT_FAMILY.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollSkibidiMewletBlockEntity>> POKEDOLL_SKIBIDI_MEWLET_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POKEDOLL_SKIBIDI_MEWLET, () -> BlockEntityType.Builder.of(PokedollSkibidiMewletBlockEntity::new, ModBlocks.POKEDOLL_SKIBIDI_MEWLET.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<EiscueShinyHeadpileBlockEntity>> EISCUE_SHINY_HEAD_PILE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.EISCUE_SHINY_HEAD_PILE, () -> BlockEntityType.Builder.of(EiscueShinyHeadpileBlockEntity::new, ModBlocks.EISCUE_SHINY_HEAD_PILE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<A09RobertFigurineBlockEntity>> A09ROBERT_FIGURINE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.A09ROBERT_FIGURINE, () -> BlockEntityType.Builder.of(A09RobertFigurineBlockEntity::new, ModBlocks.A09ROBERT_FIGURINE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<RedCommunismFigurineBlockEntity>> RED_COMMUNISM_FIGURINE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.RED_COMMUNISM_FIGURINE, () -> BlockEntityType.Builder.of(RedCommunismFigurineBlockEntity::new, ModBlocks.RED_COMMUNISM_FIGURINE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<Tropsic0FigurineBlockEntity>> TROPSIC0_FIGURINE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.TROPSIC0_FIGURINE, () -> BlockEntityType.Builder.of(Tropsic0FigurineBlockEntity::new, ModBlocks.TROPSIC0_FIGURINE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollMik03FigurineBlockEntity>> FIGURINE_MIK_03_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.MIK_03_FIGURINE, () -> BlockEntityType.Builder.of(PokedollMik03FigurineBlockEntity::new, ModBlocks.FIGURINE_MIK_03.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollPohelloFigurineBlockEntity>> FIGURINE_POHELLO_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.POHELLO_FIGURINE, () -> BlockEntityType.Builder.of(PokedollPohelloFigurineBlockEntity::new, ModBlocks.FIGURINE_POHELLO.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollCheezygrateFigurineBlockEntity>> FIGURINE_CHEEZYGRATE_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.FIGURINE_CHEEZYGRATE, () -> BlockEntityType.Builder.of(PokedollCheezygrateFigurineBlockEntity::new, ModBlocks.FIGURINE_CHEEZYGRATE.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollExhsFigurineBlockEntity>> FIGURINE_EXHS_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.FIGURINE_EXHS, () -> BlockEntityType.Builder.of(PokedollExhsFigurineBlockEntity::new, ModBlocks.FIGURINE_EXHS.get()).build(null));

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PokedollMorphFigurineBlockEntity>> FIGURINE___MORPH_BLOCK_ENTITY =
			BLOCK_ENTITIES.register(PokeIDs.FIGURINE___MORPH, () -> BlockEntityType.Builder.of(PokedollMorphFigurineBlockEntity::new, ModBlocks.FIGURINE___MORPH.get()).build(null));

	public static void register(IEventBus modEventBus) {
		BLOCK_ENTITIES.register(modEventBus);
		// Register class -> type mappings after registration
		modEventBus.addListener((net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent event) -> {
			event.enqueueWork(ModBlockEntities::registerTypeMapping);
		});
		Pokeblocks.LOGGER.info("Registering ModBlockEntities for " + Pokeblocks.MOD_ID);
	}

	private static void registerTypeMapping() {
		BlockEntityTypeRegistry.register(PokedollCalyrexBlockEntity.class, POKEDOLL_CALYREX_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyCalyrexBlockEntity.class, POKEDOLL_SHINY_CALYREX_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollCalyrexAnimatedBlockEntity.class, POKEDOLL_CALYREX_ANIMATED_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyCalyrexAnimatedBlockEntity.class, POKEDOLL_SHINY_CALYREX_ANIMATED_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollBulbasaurBlockEntity.class, POKEDOLL_BULBASAUR_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyBulbasaurBlockEntity.class, POKEDOLL_SHINY_BULBASAUR_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollBulbasaurPosedBlockEntity.class, POKEDOLL_BULBASAUR_POSED_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyBulbasaurPosedBlockEntity.class, POKEDOLL_SHINY_BULBASAUR_POSED_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollSquirtleBlockEntity.class, POKEDOLL_SQUIRTLE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinySquirtleBlockEntity.class, POKEDOLL_SHINY_SQUIRTLE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollCharmanderBlockEntity.class, POKEDOLL_CHARMANDER_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyCharmanderBlockEntity.class, POKEDOLL_SHINY_CHARMANDER_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollLickitungBlockEntity.class, POKEDOLL_LICKITUNG_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyLickitungBlockEntity.class, POKEDOLL_SHINY_LICKITUNG_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollMareepBlockEntity.class, POKEDOLL_MAREEP_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyMareepBlockEntity.class, POKEDOLL_SHINY_MAREEP_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollFlaaffyBlockEntity.class, POKEDOLL_FLAAFFY_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyFlaaffyBlockEntity.class, POKEDOLL_SHINY_FLAAFFY_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollSmolivBlockEntity.class, POKEDOLL_SMOLIV_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinySmolivBlockEntity.class, POKEDOLL_SHINY_SMOLIV_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollDollivBlockEntity.class, POKEDOLL_DOLLIV_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyDollivBlockEntity.class, POKEDOLL_SHINY_DOLLIV_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollArbolivaBlockEntity.class, POKEDOLL_ARBOLIVA_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyArbolivaBlockEntity.class, POKEDOLL_SHINY_ARBOLIVA_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollWashingMachineBlockEntity.class, POKEDOLL_WASHING_MACHINE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollSnorlaxBlockEntity.class, POKEDOLL_SNORLAX_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinySnorlaxBlockEntity.class, POKEDOLL_SHINY_SNORLAX_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollAmpharosBlockEntity.class, POKEDOLL_AMPHAROS_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyAmpharosBlockEntity.class, POKEDOLL_SHINY_AMPHAROS_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollSentretBlockEntity.class, POKEDOLL_SENTRET_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinySentretBlockEntity.class, POKEDOLL_SHINY_SENTRET_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollFurretBlockEntity.class, POKEDOLL_FURRET_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyFurretBlockEntity.class, POKEDOLL_SHINY_FURRET_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollApplinBasketBlockEntity.class, POKEDOLL_APPLIN_BASKET_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyApplinBasketBlockEntity.class, POKEDOLL_SHINY_APPLIN_BASKET_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollMunchlaxBlockEntity.class, POKEDOLL_MUNCHLAX_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyMunchlaxBlockEntity.class, POKEDOLL_SHINY_MUNCHLAX_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollRabscaBlockEntity.class, POKEDOLL_RABSCA_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyRabscaBlockEntity.class, POKEDOLL_SHINY_RABSCA_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollRellorBlockEntity.class, POKEDOLL_RELLOR_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyRellorBlockEntity.class, POKEDOLL_SHINY_RELLOR_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollWartortleBlockEntity.class, POKEDOLL_WARTORTLE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyWartortleBlockEntity.class, POKEDOLL_SHINY_WARTORTLE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollSableyeBlockEntity.class, POKEDOLL_SABLEYE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinySableyeBlockEntity.class, POKEDOLL_SHINY_SABLEYE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollAbsolBlockEntity.class, POKEDOLL_ABSOL_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyAbsolBlockEntity.class, POKEDOLL_SHINY_ABSOL_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollHappinyBlockEntity.class, POKEDOLL_HAPPINY_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyHappinyBlockEntity.class, POKEDOLL_SHINY_HAPPINY_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollIvysaurBlockEntity.class, POKEDOLL_IVYSAUR_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyIvysaurBlockEntity.class, POKEDOLL_SHINY_IVYSAUR_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollVenusaurBlockEntity.class, POKEDOLL_VENUSAUR_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyVenusaurBlockEntity.class, POKEDOLL_SHINY_VENUSAUR_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollAiruhseaFigurineBlockEntity.class, POKEDOLL_AIRUHSEA_FIGURINE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollDamorgoFigurineBlockEntity.class, POKEDOLL_DAMORGO_FIGURINE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollDoncheadleFigurineBlockEntity.class, POKEDOLL_DONCHEADLE_FIGURINE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollMagikarpFishbowlBlockEntity.class, POKEDOLL_MAGIKARP_FISHBOWL_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyMagikarpFishbowlBlockEntity.class, POKEDOLL_SHINY_MAGIKARP_FISHBOWL_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollPokemonTrophyBlockEntity.class, POKEDOLL_POKEMON_TROPHY_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollBlastoiseBlockEntity.class, POKEDOLL_BLASTOISE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyBlastoiseBlockEntity.class, POKEDOLL_SHINY_BLASTOISE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollSwinubBlockEntity.class, POKEDOLL_SWINUB_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinySwinubBlockEntity.class, POKEDOLL_SHINY_SWINUB_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollWooperBlockEntity.class, POKEDOLL_WOOPER_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyWooperBlockEntity.class, POKEDOLL_SHINY_WOOPER_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollQuagsireBlockEntity.class, POKEDOLL_QUAGSIRE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyQuagsireBlockEntity.class, POKEDOLL_SHINY_QUAGSIRE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticAbsolBlockEntity.class, GIGANTIC_POKEDOLL_ABSOL_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyAbsolBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_ABSOL_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticAmpharosBlockEntity.class, GIGANTIC_POKEDOLL_AMPHAROS_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyAmpharosBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_AMPHAROS_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticArbolivaBlockEntity.class, GIGANTIC_POKEDOLL_ARBOLIVA_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyArbolivaBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_ARBOLIVA_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticBlastoiseBlockEntity.class, GIGANTIC_POKEDOLL_BLASTOISE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyBlastoiseBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_BLASTOISE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticBulbasaurBlockEntity.class, GIGANTIC_POKEDOLL_BULBASAUR_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticBulbasaurPosedBlockEntity.class, GIGANTIC_POKEDOLL_BULBASAUR_POSED_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyBulbasaurBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_BULBASAUR_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyBulbasaurPosedBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_BULBASAUR_POSED_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticCalyrexBlockEntity.class, GIGANTIC_POKEDOLL_CALYREX_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyCalyrexBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_CALYREX_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticCalyrexAnimatedBlockEntity.class, GIGANTIC_POKEDOLL_CALYREX_ANIMATED_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyCalyrexAnimatedBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_CALYREX_ANIMATED_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticCharmanderBlockEntity.class, GIGANTIC_POKEDOLL_CHARMANDER_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyCharmanderBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_CHARMANDER_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticDollivBlockEntity.class, GIGANTIC_POKEDOLL_DOLLIV_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyDollivBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_DOLLIV_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticFlaaffyBlockEntity.class, GIGANTIC_POKEDOLL_FLAAFFY_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyFlaaffyBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_FLAAFFY_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticFurretBlockEntity.class, GIGANTIC_POKEDOLL_FURRET_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyFurretBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_FURRET_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticHappinyBlockEntity.class, GIGANTIC_POKEDOLL_HAPPINY_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyHappinyBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_HAPPINY_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticIvysaurBlockEntity.class, GIGANTIC_POKEDOLL_IVYSAUR_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyIvysaurBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_IVYSAUR_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticLickitungBlockEntity.class, GIGANTIC_POKEDOLL_LICKITUNG_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyLickitungBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_LICKITUNG_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticMareepBlockEntity.class, GIGANTIC_POKEDOLL_MAREEP_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyMareepBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_MAREEP_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticMunchlaxBlockEntity.class, GIGANTIC_POKEDOLL_MUNCHLAX_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyMunchlaxBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_MUNCHLAX_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticQuagsireBlockEntity.class, GIGANTIC_POKEDOLL_QUAGSIRE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyQuagsireBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_QUAGSIRE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticRabscaBlockEntity.class, GIGANTIC_POKEDOLL_RABSCA_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyRabscaBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_RABSCA_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticRellorBlockEntity.class, GIGANTIC_POKEDOLL_RELLOR_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyRellorBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_RELLOR_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticSableyeBlockEntity.class, GIGANTIC_POKEDOLL_SABLEYE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinySableyeBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_SABLEYE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticSentretBlockEntity.class, GIGANTIC_POKEDOLL_SENTRET_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinySentretBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_SENTRET_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticSmolivBlockEntity.class, GIGANTIC_POKEDOLL_SMOLIV_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinySmolivBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_SMOLIV_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticSnorlaxBlockEntity.class, GIGANTIC_POKEDOLL_SNORLAX_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinySnorlaxBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_SNORLAX_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticSquirtleBlockEntity.class, GIGANTIC_POKEDOLL_SQUIRTLE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinySquirtleBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_SQUIRTLE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticSwinubBlockEntity.class, GIGANTIC_POKEDOLL_SWINUB_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinySwinubBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_SWINUB_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticVenusaurBlockEntity.class, GIGANTIC_POKEDOLL_VENUSAUR_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyVenusaurBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_VENUSAUR_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticWartortleBlockEntity.class, GIGANTIC_POKEDOLL_WARTORTLE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyWartortleBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_WARTORTLE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticWashingMachineBlockEntity.class, GIGANTIC_POKEDOLL_WASHING_MACHINE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticWooperBlockEntity.class, GIGANTIC_POKEDOLL_WOOPER_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyWooperBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_WOOPER_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGastlyBlockEntity.class, POKEDOLL_GASTLY_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyGastlyBlockEntity.class, POKEDOLL_SHINY_GASTLY_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGengarBlockEntity.class, POKEDOLL_GENGAR_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyGengarBlockEntity.class, POKEDOLL_SHINY_GENGAR_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollDrifloonBlockEntity.class, POKEDOLL_DRIFLOON_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyDrifloonBlockEntity.class, POKEDOLL_SHINY_DRIFLOON_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollRookideeBlockEntity.class, POKEDOLL_ROOKIDEE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyRookideeBlockEntity.class, POKEDOLL_SHINY_ROOKIDEE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollCorvisquireBlockEntity.class, POKEDOLL_CORVISQUIRE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyCorvisquireBlockEntity.class, POKEDOLL_SHINY_CORVISQUIRE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollCorviknightBlockEntity.class, POKEDOLL_CORVIKNIGHT_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyCorviknightBlockEntity.class, POKEDOLL_SHINY_CORVIKNIGHT_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollStonjournerBlockEntity.class, POKEDOLL_STONJOURNER_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyStonjournerBlockEntity.class, POKEDOLL_SHINY_STONJOURNER_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticCorviknightBlockEntity.class, GIGANTIC_POKEDOLL_CORVIKNIGHT_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyCorviknightBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_CORVIKNIGHT_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticCorvisquireBlockEntity.class, GIGANTIC_POKEDOLL_CORVISQUIRE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyCorvisquireBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_CORVISQUIRE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticDrifloonBlockEntity.class, GIGANTIC_POKEDOLL_DRIFLOON_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyDrifloonBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_DRIFLOON_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticGastlyBlockEntity.class, GIGANTIC_POKEDOLL_GASTLY_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyGastlyBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_GASTLY_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticGengarBlockEntity.class, GIGANTIC_POKEDOLL_GENGAR_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyGengarBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_GENGAR_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticRookideeBlockEntity.class, GIGANTIC_POKEDOLL_ROOKIDEE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyRookideeBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_ROOKIDEE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticStonjournerBlockEntity.class, GIGANTIC_POKEDOLL_STONJOURNER_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyStonjournerBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_STONJOURNER_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollEeveeBlockEntity.class, POKEDOLL_EEVEE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyEeveeBlockEntity.class, POKEDOLL_SHINY_EEVEE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollSandygastBlockEntity.class, POKEDOLL_SANDYGAST_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinySandygastBlockEntity.class, POKEDOLL_SHINY_SANDYGAST_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollPalossandBlockEntity.class, POKEDOLL_PALOSSAND_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyPalossandBlockEntity.class, POKEDOLL_SHINY_PALOSSAND_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGholdengoBlockEntity.class, POKEDOLL_GHOLDENGO_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyGholdengoBlockEntity.class, POKEDOLL_SHINY_GHOLDENGO_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollNetheriteGholdengoBlockEntity.class, POKEDOLL_NETHERITE_GHOLDENGO_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyNetheriteGholdengoBlockEntity.class, POKEDOLL_SHINY_NETHERITE_GHOLDENGO_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticEeveeBlockEntity.class, GIGANTIC_POKEDOLL_EEVEE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyEeveeBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_EEVEE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticGholdengoBlockEntity.class, GIGANTIC_POKEDOLL_GHOLDENGO_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyGholdengoBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_GHOLDENGO_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticNetheriteGholdengoBlockEntity.class, GIGANTIC_POKEDOLL_NETHERITE_GHOLDENGO_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyNetheriteGholdengoBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_NETHERITE_GHOLDENGO_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticPalossandBlockEntity.class, GIGANTIC_POKEDOLL_PALOSSAND_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyPalossandBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_PALOSSAND_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticSandygastBlockEntity.class, GIGANTIC_POKEDOLL_SANDYGAST_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinySandygastBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_SANDYGAST_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShellderBlockEntity.class, POKEDOLL_SHELLDER_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyShellderBlockEntity.class, POKEDOLL_SHINY_SHELLDER_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollCloysterBlockEntity.class, POKEDOLL_CLOYSTER_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyCloysterBlockEntity.class, POKEDOLL_SHINY_CLOYSTER_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollWailmerBlockEntity.class, POKEDOLL_WAILMER_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyWailmerBlockEntity.class, POKEDOLL_SHINY_WAILMER_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollWailordBlockEntity.class, POKEDOLL_WAILORD_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyWailordBlockEntity.class, POKEDOLL_SHINY_WAILORD_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollTropiusBlockEntity.class, POKEDOLL_TROPIUS_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyTropiusBlockEntity.class, POKEDOLL_SHINY_TROPIUS_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollKyogreBlockEntity.class, POKEDOLL_KYOGRE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyKyogreBlockEntity.class, POKEDOLL_SHINY_KYOGRE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticCloysterBlockEntity.class, GIGANTIC_POKEDOLL_CLOYSTER_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyCloysterBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_CLOYSTER_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticKyogreBlockEntity.class, GIGANTIC_POKEDOLL_KYOGRE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyKyogreBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_KYOGRE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShellderBlockEntity.class, GIGANTIC_POKEDOLL_SHELLDER_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyShellderBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_SHELLDER_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticTropiusBlockEntity.class, GIGANTIC_POKEDOLL_TROPIUS_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyTropiusBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_TROPIUS_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticWailmerBlockEntity.class, GIGANTIC_POKEDOLL_WAILMER_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyWailmerBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_WAILMER_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticWailordBlockEntity.class, GIGANTIC_POKEDOLL_WAILORD_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyWailordBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_WAILORD_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticMarshadowBlockEntity.class, GIGANTIC_POKEDOLL_MARSHADOW_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyMarshadowBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_MARSHADOW_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticMarshadowZenithBlockEntity.class, GIGANTIC_POKEDOLL_MARSHADOW_ZENITH_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyMarshadowZenithBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_MARSHADOW_ZENITH_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticPhantumpBlockEntity.class, GIGANTIC_POKEDOLL_PHANTUMP_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyPhantumpBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_PHANTUMP_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticPumpkabooBlockEntity.class, GIGANTIC_POKEDOLL_PUMPKABOO_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyPumpkabooBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_PUMPKABOO_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticTrevenantBlockEntity.class, GIGANTIC_POKEDOLL_TREVENANT_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyTrevenantBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_TREVENANT_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticBellossomBlockEntity.class, GIGANTIC_POKEDOLL_BELLOSSOM_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyBellossomBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_BELLOSSOM_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticMimikyuBlockEntity.class, GIGANTIC_POKEDOLL_MIMIKYU_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyMimikyuBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_MIMIKYU_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticRowletBlockEntity.class, GIGANTIC_POKEDOLL_ROWLET_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyRowletBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_ROWLET_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticBearticBlockEntity.class, GIGANTIC_POKEDOLL_BEARTIC_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyBearticBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_BEARTIC_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticCetoddleBlockEntity.class, GIGANTIC_POKEDOLL_CETODDLE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyCetoddleBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_CETODDLE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticCubchooBlockEntity.class, GIGANTIC_POKEDOLL_CUBCHOO_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyCubchooBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_CUBCHOO_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticAnimatedCubchooBlockEntity.class, GIGANTIC_POKEDOLL_ANIMATED_CUBCHOO_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyAnimatedCubchooBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_ANIMATED_CUBCHOO_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticDelibirdBlockEntity.class, GIGANTIC_POKEDOLL_DELIBIRD_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyDelibirdBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_DELIBIRD_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticEiscueBlockEntity.class, GIGANTIC_POKEDOLL_EISCUE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyEiscueBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_EISCUE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticFrigibaxBlockEntity.class, GIGANTIC_POKEDOLL_FRIGIBAX_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyFrigibaxBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_FRIGIBAX_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticFroslassBlockEntity.class, GIGANTIC_POKEDOLL_FROSLASS_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyFroslassBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_FROSLASS_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticGlalieBlockEntity.class, GIGANTIC_POKEDOLL_GLALIE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyGlalieBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_GLALIE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticHeadpileBlockEntity.class, GIGANTIC_EISCUE_HEAD_PILE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyHeadpileBlockEntity.class, GIGANTIC_SHINY_EISCUE_HEAD_PILE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticLuvdiscBlockEntity.class, GIGANTIC_POKEDOLL_LUVDISC_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyLuvdiscBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_LUVDISC_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticNoiceBlockEntity.class, GIGANTIC_POKEDOLL_NOICE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyNoiceBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_NOICE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticPiloswineBlockEntity.class, GIGANTIC_POKEDOLL_PILOSWINE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyPiloswineBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_PILOSWINE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticRioluBlockEntity.class, GIGANTIC_POKEDOLL_RIOLU_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyRioluBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_RIOLU_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticSnoruntBlockEntity.class, GIGANTIC_POKEDOLL_SNORUNT_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinySnoruntBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_SNORUNT_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticSnoruntFamilyBlockEntity.class, GIGANTIC_POKEDOLL_SNORUNT_FAMILY_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinySnoruntFamilyBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_SNORUNT_FAMILY_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticSphealBlockEntity.class, GIGANTIC_POKEDOLL_SPHEAL_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinySphealBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_SPHEAL_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticTreeckoBlockEntity.class, GIGANTIC_POKEDOLL_TREECKO_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticShinyTreeckoBlockEntity.class, GIGANTIC_POKEDOLL_SHINY_TREECKO_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGiganticSkibidiMewletBlockEntity.class, GIGANTIC_POKEDOLL_SKIBIDI_MEWLET_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollPhantumpBlockEntity.class, POKEDOLL_PHANTUMP_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyPhantumpBlockEntity.class, POKEDOLL_SHINY_PHANTUMP_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollPumpkabooBlockEntity.class, POKEDOLL_PUMPKABOO_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyPumpkabooBlockEntity.class, POKEDOLL_SHINY_PUMPKABOO_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollTrevenantBlockEntity.class, POKEDOLL_TREVENANT_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyTrevenantBlockEntity.class, POKEDOLL_SHINY_TREVENANT_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollMarshadowBlockEntity.class, POKEDOLL_MARSHADOW_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyMarshadowBlockEntity.class, POKEDOLL_SHINY_MARSHADOW_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollMarshadowZenithBlockEntity.class, POKEDOLL_MARSHADOW_ZENITH_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyMarshadowZenithBlockEntity.class, POKEDOLL_SHINY_MARSHADOW_ZENITH_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollBellossomBlockEntity.class, POKEDOLL_BELLOSSOM_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyBellossomBlockEntity.class, POKEDOLL_SHINY_BELLOSSOM_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollRowletBlockEntity.class, POKEDOLL_ROWLET_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyRowletBlockEntity.class, POKEDOLL_SHINY_ROWLET_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollMimikyuBlockEntity.class, POKEDOLL_MIMIKYU_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyMimikyuBlockEntity.class, POKEDOLL_SHINY_MIMIKYU_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollPiloswineBlockEntity.class, POKEDOLL_PILOSWINE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyPiloswineBlockEntity.class, POKEDOLL_SHINY_PILOSWINE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollCubchooBlockEntity.class, POKEDOLL_CUBCHOO_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyCubchooBlockEntity.class, POKEDOLL_SHINY_CUBCHOO_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollBearticBlockEntity.class, POKEDOLL_BEARTIC_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyBearticBlockEntity.class, POKEDOLL_SHINY_BEARTIC_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollEiscueBlockEntity.class, POKEDOLL_EISCUE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyEiscueBlockEntity.class, POKEDOLL_SHINY_EISCUE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollNoiceBlockEntity.class, POKEDOLL_EISCUE_NOICE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyNoiceBlockEntity.class, POKEDOLL_SHINY_EISCUE_NOICE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(EiscueHeadpileBlockEntity.class, EISCUE_HEAD_PILE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollCetoddleBlockEntity.class, POKEDOLL_CETODDLE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyCetoddleBlockEntity.class, POKEDOLL_SHINY_CETODDLE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollLuvdiscCushionBlockEntity.class, POKEDOLL_LUVDISC_CUSHION_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollDelibirdBlockEntity.class, POKEDOLL_DELIBIRD_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyDelibirdBlockEntity.class, POKEDOLL_SHINY_DELIBIRD_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollTreeckoBlockEntity.class, POKEDOLL_TREECKO_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyTreeckoBlockEntity.class, POKEDOLL_SHINY_TREECKO_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollSnoruntBlockEntity.class, POKEDOLL_SNORUNT_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinySnoruntBlockEntity.class, POKEDOLL_SHINY_SNORUNT_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollGlalieBlockEntity.class, POKEDOLL_GLALIE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyGlalieBlockEntity.class, POKEDOLL_SHINY_GLALIE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollSphealBlockEntity.class, POKEDOLL_SPHEAL_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinySphealBlockEntity.class, POKEDOLL_SHINY_SPHEAL_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollLuvdiscBlockEntity.class, POKEDOLL_LUVDISC_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyLuvdiscBlockEntity.class, POKEDOLL_SHINY_LUVDISC_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollRioluBlockEntity.class, POKEDOLL_RIOLU_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyRioluBlockEntity.class, POKEDOLL_SHINY_RIOLU_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollFroslassBlockEntity.class, POKEDOLL_FROSLASS_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyFroslassBlockEntity.class, POKEDOLL_SHINY_FROSLASS_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollFrigibaxBlockEntity.class, POKEDOLL_FRIGIBAX_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyFrigibaxBlockEntity.class, POKEDOLL_SHINY_FRIGIBAX_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollAnimatedCubchooBlockEntity.class, POKEDOLL_ANIMATED_CUBCHOO_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinyAnimatedCubchooBlockEntity.class, POKEDOLL_SHINY_ANIMATED_CUBCHOO_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollSnoruntFamilyBlockEntity.class, POKEDOLL_SNORUNT_FAMILY_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollShinySnoruntFamilyBlockEntity.class, POKEDOLL_SHINY_SNORUNT_FAMILY_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollSkibidiMewletBlockEntity.class, POKEDOLL_SKIBIDI_MEWLET_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(EiscueShinyHeadpileBlockEntity.class, EISCUE_SHINY_HEAD_PILE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(A09RobertFigurineBlockEntity.class, A09ROBERT_FIGURINE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(RedCommunismFigurineBlockEntity.class, RED_COMMUNISM_FIGURINE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(Tropsic0FigurineBlockEntity.class, TROPSIC0_FIGURINE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollMik03FigurineBlockEntity.class, FIGURINE_MIK_03_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollPohelloFigurineBlockEntity.class, FIGURINE_POHELLO_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollCheezygrateFigurineBlockEntity.class, FIGURINE_CHEEZYGRATE_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollExhsFigurineBlockEntity.class, FIGURINE_EXHS_BLOCK_ENTITY.get());
		BlockEntityTypeRegistry.register(PokedollMorphFigurineBlockEntity.class, FIGURINE___MORPH_BLOCK_ENTITY.get());
	}

}
