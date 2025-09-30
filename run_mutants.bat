for  %%x in (
AOIS_1017
			AOIS_1018
			AOIS_1019
			AOIS_1020
			AOIS_1025
			AOIS_1026
			AOIS_1027
			AOIS_1028
			AOIS_1029
			AOIS_1030
			AOIS_1031
			
			AOIS_1033
			AOIS_1034
			AOIU_108
			AORS_48
			AORS_49
			COI_85
			COI_86
			LOI_350
			LOI_351
			LOI_353
			LOI_354
			LOI_356
			ROR_540
			ROR_541
			ROR_542
			ROR_543
			ROR_544
			ROR_547
			ROR_548
			ROR_549
			ROR_550
			ROR_551
			ROR_552
			ROR_553
			SDL_296
			SDL_297
			
			SDL_300
			SDL_301
			SDL_302
			
			VDL_209

			) do (
				for /l %%i in (1,1,1) do run_mttester.bat %%x %%i
				)

pause;