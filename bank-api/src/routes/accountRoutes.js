const express = require("express");
const router = express.Router();
const controller = require("../controllers/accountController");

router.get("/account/:id", controller.getAccount);

module.exports = router;
